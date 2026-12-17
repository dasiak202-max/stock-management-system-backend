package rw.kessy.stock_management_system.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import rw.kessy.stock_management_system.domain.StockOrder;
import rw.kessy.stock_management_system.domain.StockOrderStatus;
import rw.kessy.stock_management_system.repository.ReceivedItemRepository;
import rw.kessy.stock_management_system.repository.StockOrderRepository;

@Service
public class StockOrderService {
    @Autowired
    private StockOrderRepository stockOrderRepository;

    @Autowired
    private ReceivedItemRepository receivedItemRepository;

    public String save(StockOrder stockOrder) {
        if (stockOrder.getOrderDate().isBefore(LocalDate.now())) {
            return "Stock order date cannot be in the past";
        }
        if (stockOrderRepository.existsByStorekeeperAndOrderDateAndStatusNot(
                stockOrder.getStorekeeper(), stockOrder.getOrderDate(), StockOrderStatus.VOIDED)) {
            return "Storekeeper already has a stock order on that date";
        }
        stockOrder.setStatus(StockOrderStatus.PLACED);
        stockOrderRepository.save(stockOrder);
        return "Stock order saved successfully";
    }

    public List<StockOrder> getAll() {
        return stockOrderRepository.findAll();
    }

    public Optional<StockOrder> getById(UUID id) {
        return stockOrderRepository.findById(id);
    }

    public String update(UUID id, StockOrder newOrder) {
        Optional<StockOrder> found = stockOrderRepository.findById(id);
        if (found.isPresent()) {
            StockOrder existing = found.get();
            existing.setOrderDate(newOrder.getOrderDate());
            existing.setOrderReference(newOrder.getOrderReference());
            existing.setTotalAmount(newOrder.getTotalAmount());
            existing.setVendor(newOrder.getVendor());
            existing.setStorekeeper(newOrder.getStorekeeper());
            stockOrderRepository.save(existing);
            return "Stock order updated successfully";
        } else {
            return "The stock order with that id does not exist";
        }
    }

    public String delete(UUID id) {
        Optional<StockOrder> found = stockOrderRepository.findById(id);
        if (found.isEmpty()) {
            return "The stock order with that id does not exist";
        }
        if (receivedItemRepository.existsByStockOrder(found.get())) {
            return "That stock order has received items, delete them first";
        }
        stockOrderRepository.deleteById(id);
        return "Stock order deleted successfully";
    }

    public List<StockOrder> getByStatus(StockOrderStatus status) {
        return stockOrderRepository.findByStatusOrderByOrderDateAsc(status);
    }

    public List<StockOrder> getBetween(LocalDate start, LocalDate end) {
        return stockOrderRepository.findByOrderDateBetweenOrderByOrderDateAsc(start, end);
    }

    public String changeStatus(UUID id, StockOrderStatus newStatus) {
        Optional<StockOrder> found = stockOrderRepository.findById(id);
        if (found.isEmpty()) {
            return "The stock order with that id does not exist";
        }
        StockOrder order = found.get();
        StockOrderStatus current = order.getStatus();

        boolean allowed = false;
        if (current == StockOrderStatus.PLACED) {
            allowed = (newStatus == StockOrderStatus.DISPATCHED || newStatus == StockOrderStatus.VOIDED);
        } else if (current == StockOrderStatus.DISPATCHED) {
            allowed = (newStatus == StockOrderStatus.RECEIVED || newStatus == StockOrderStatus.VOIDED);
        }

        if (!allowed) {
            return "Cannot change status from " + current + " to " + newStatus;
        }
        order.setStatus(newStatus);
        stockOrderRepository.save(order);
        return "Stock order status updated successfully";
    }

    public List<Object[]> countPerStatus() {
        return stockOrderRepository.countStockOrdersPerStatus();
    }

    @Transactional
    public String cancelDay(UUID storekeeperId, LocalDate date) {
        int count = stockOrderRepository.cancelDay(
                storekeeperId, date, StockOrderStatus.VOIDED, StockOrderStatus.RECEIVED);
        return count + " stock orders cancelled";
    }

    public Page<StockOrder> getPage(Pageable pageable) {
        return stockOrderRepository.findAll(pageable);
    }
}
