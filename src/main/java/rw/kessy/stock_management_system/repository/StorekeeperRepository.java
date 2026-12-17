package rw.kessy.stock_management_system.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import rw.kessy.stock_management_system.domain.Storekeeper;

@Repository 
public interface StorekeeperRepository extends JpaRepository<Storekeeper, UUID> {
}
