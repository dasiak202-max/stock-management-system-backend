package rw.kessy.stock_management_system.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import rw.kessy.stock_management_system.domain.ProductCategory;

@Repository
public interface ProductCategoryRepository extends JpaRepository<ProductCategory, UUID> {
    @Query("SELECT c FROM ProductCategory c WHERE c.storekeepers IS EMPTY")
    List<ProductCategory> findUnusedProductCategories();
}
