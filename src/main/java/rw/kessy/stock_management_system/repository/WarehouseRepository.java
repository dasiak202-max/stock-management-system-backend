package rw.kessy.stock_management_system.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import rw.kessy.stock_management_system.domain.Warehouse;

@Repository
public interface WarehouseRepository extends JpaRepository<Warehouse, UUID> {
    
}
