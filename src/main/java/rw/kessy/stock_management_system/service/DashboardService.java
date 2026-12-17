package rw.kessy.stock_management_system.service;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import rw.kessy.stock_management_system.domain.StockOrderStatus;
import rw.kessy.stock_management_system.repository.ReceivedItemRepository;
import rw.kessy.stock_management_system.repository.StockOrderRepository;
import rw.kessy.stock_management_system.repository.StorekeeperRepository;
import rw.kessy.stock_management_system.repository.VendorRepository;
import rw.kessy.stock_management_system.repository.WarehouseRepository;

@Service
public class DashboardService {
    @Autowired
    private VendorRepository vendorRepository;

    @Autowired
    private StorekeeperRepository storekeeperRepository;

    @Autowired
    private WarehouseRepository warehouseRepository;

    @Autowired
    private StockOrderRepository stockOrderRepository;

    @Autowired
    private ReceivedItemRepository receivedItemRepository;

    public Map<String, Long> getSummary() {
        Map<String, Long> summary = new LinkedHashMap<>();
        summary.put("vendors", vendorRepository.count());
        summary.put("storekeepers", storekeeperRepository.count());
        summary.put("freeWarehouses", (long) warehouseRepository.findFreeWarehouses().size());
        summary.put("ordersToday", stockOrderRepository.countByOrderDate(LocalDate.now()));
        summary.put("placed", stockOrderRepository.countByStatus(StockOrderStatus.PLACED));
        summary.put("receivedItems", receivedItemRepository.count());
        return summary;
    }
}
