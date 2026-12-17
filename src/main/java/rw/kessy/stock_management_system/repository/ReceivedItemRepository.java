package rw.kessy.stock_management_system.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import rw.kessy.stock_management_system.domain.ReceivedItem;
import rw.kessy.stock_management_system.domain.StockOrder;

@Repository
public interface ReceivedItemRepository extends JpaRepository<ReceivedItem, UUID> {
    @Query("SELECT d FROM ReceivedItem d WHERE d.stockOrder.vendor.vendorCode = :vendorCode "
         + "ORDER BY d.receivedDate DESC")
    List<ReceivedItem> findByVendorCode(@Param("vendorCode") String vendorCode);

    boolean existsByStockOrder(StockOrder stockOrder);
}
