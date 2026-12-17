package rw.kessy.stock_management_system.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import rw.kessy.stock_management_system.domain.Vendor;

@Repository
public interface VendorRepository extends JpaRepository<Vendor, UUID> {
    List<Vendor> findByCompanyNameIgnoreCaseOrderByContactNameAsc(String companyName);

    @Query("SELECT DISTINCT o.vendor FROM StockOrder o WHERE o.storekeeper.id = :storekeeperId")
    List<Vendor> findVendorsOfStorekeeper(@Param("storekeeperId") UUID storekeeperId);
}
