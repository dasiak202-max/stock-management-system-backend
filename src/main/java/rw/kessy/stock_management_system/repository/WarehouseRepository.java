package rw.kessy.stock_management_system.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import rw.kessy.stock_management_system.domain.Warehouse;

@Repository
public interface WarehouseRepository extends JpaRepository<Warehouse, UUID> {
    @Query("SELECT w FROM Warehouse w WHERE NOT EXISTS "
         + "(SELECT s FROM Storekeeper s WHERE s.warehouse = w) "
         + "ORDER BY w.warehouseNumber")
    List<Warehouse> findFreeWarehouses();

    Optional<Warehouse> findByWarehouseNumber(int warehouseNumber);
}
