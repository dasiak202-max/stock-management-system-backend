package rw.kessy.stock_management_system.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import rw.kessy.stock_management_system.domain.Storekeeper;
import rw.kessy.stock_management_system.domain.Warehouse;

@Repository
public interface StorekeeperRepository extends JpaRepository<Storekeeper, UUID> {
    @Query("SELECT s FROM Storekeeper s JOIN s.productCategories c "
         + "WHERE LOWER(c.name) = LOWER(:name)")
    List<Storekeeper> findByProductCategoryName(@Param("name") String name);

    boolean existsByWarehouse(Warehouse warehouse);
}
