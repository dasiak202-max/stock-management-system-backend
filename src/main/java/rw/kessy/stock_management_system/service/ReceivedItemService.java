package rw.kessy.stock_management_system.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import rw.kessy.stock_management_system.domain.ReceivedItem;
import rw.kessy.stock_management_system.domain.StockOrder;
import rw.kessy.stock_management_system.domain.StockOrderStatus;
import rw.kessy.stock_management_system.repository.ReceivedItemRepository;
import rw.kessy.stock_management_system.repository.StockOrderRepository;

@Service
public class ReceivedItemService {
    @Autowired
    private ReceivedItemRepository receivedItemRepository;

    @Autowired
    private StockOrderRepository stockOrderRepository;

    public String save(UUID stockOrderId, ReceivedItem receivedItem) {
        Optional<StockOrder> found = stockOrderRepository.findById(stockOrderId);
        if (found.isEmpty()) {
            return "The stock order with that id does not exist";
        }
        StockOrder order = found.get();
        if (order.getStatus() != StockOrderStatus.RECEIVED) {
            return "Received items are only for RECEIVED stock orders";
        }
        receivedItem.setReceivedDate(LocalDate.now());
        receivedItem.setStockOrder(order);
        receivedItemRepository.save(receivedItem);
        return "Received item saved successfully";
    }

    public List<ReceivedItem> getAll() {
        return receivedItemRepository.findAll();
    }

    public Optional<ReceivedItem> getById(UUID id) {
        return receivedItemRepository.findById(id);
    }

    public List<ReceivedItem> getByVendorCode(String vendorCode) {
        return receivedItemRepository.findByVendorCode(vendorCode);
    }

    public String delete(UUID id) {
        if (receivedItemRepository.existsById(id)) {
            receivedItemRepository.deleteById(id);
            return "Received item deleted successfully";
        } else {
            return "The received item with that id does not exist";
        }
    }
}
