package rw.kessy.stock_management_system.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import rw.kessy.stock_management_system.domain.ProductCategory;
import rw.kessy.stock_management_system.repository.ProductCategoryRepository;

@Service
public class ProductCategoryService {
    @Autowired
    private ProductCategoryRepository productCategoryRepository;

    public String save(ProductCategory productCategory) {
        productCategoryRepository.save(productCategory);
        return "Product category saved successfully";
    }

    public List<ProductCategory> getAll() {
        return productCategoryRepository.findAll();
    }

    public Optional<ProductCategory> getById(UUID id) {
        return productCategoryRepository.findById(id);
    }

    public String update(UUID id, ProductCategory newCategory) {
        Optional<ProductCategory> found = productCategoryRepository.findById(id);
        if (found.isPresent()) {
            ProductCategory existing = found.get();
            existing.setName(newCategory.getName());
            productCategoryRepository.save(existing);
            return "Product category updated successfully";
        } else {
            return "The product category with that id does not exist";
        }
    }

    public String delete(UUID id) {
        if (productCategoryRepository.existsById(id)) {
            productCategoryRepository.deleteById(id);
            return "Product category deleted successfully";
        } else {
            return "The product category with that id does not exist";
        }
    }

    public List<ProductCategory> getUnused() {
        return productCategoryRepository.findUnusedProductCategories();
    }
}
