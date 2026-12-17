package rw.kessy.stock_management_system.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import rw.kessy.stock_management_system.domain.StockOrder;
import rw.kessy.stock_management_system.domain.StockOrderStatus;
import rw.kessy.stock_management_system.domain.Storekeeper;

@Repository
public interface StockOrderRepository extends JpaRepository<StockOrder, UUID> {
    List<StockOrder> findByStatusOrderByOrderDateAsc(StockOrderStatus status);

    List<StockOrder> findByOrderDateBetweenOrderByOrderDateAsc(LocalDate start, LocalDate end);

    boolean existsByStorekeeperAndOrderDateAndStatusNot(Storekeeper storekeeper, LocalDate orderDate, StockOrderStatus status);

    @Query("SELECT o.status, COUNT(o) FROM StockOrder o GROUP BY o.status")
    List<Object[]> countStockOrdersPerStatus();

    @Modifying
    @Query("UPDATE StockOrder o SET o.status = :voided "
         + "WHERE o.storekeeper.id = :storekeeperId AND o.orderDate = :date AND o.status <> :received")
    int cancelDay(@Param("storekeeperId") UUID storekeeperId,
                  @Param("date") LocalDate date,
                  @Param("voided") StockOrderStatus voided,
                  @Param("received") StockOrderStatus received);

    long countByOrderDate(LocalDate orderDate);
    long countByStatus(StockOrderStatus status);
}
