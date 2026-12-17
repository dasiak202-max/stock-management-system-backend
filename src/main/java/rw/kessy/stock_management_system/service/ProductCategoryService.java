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
        return "The Product category saved successfully";
    }

    public List<ProductCategory> getAll() {
        return productCategoryRepository.findAll();
    }

    public Optional<ProductCategory> getById(UUID id) {
        return productCategoryRepository.findById(id);
    }

    public String update(UUID id, ProductCategory newData){
        Optional<ProductCategory> found = productCategoryRepository.findById(id);
        if (found.isEmpty()) {
            return "Product category with that id does not exist";
        } 
        ProductCategory existing = found.get();
        existing.setName(newData.getName());
        productCategoryRepository.save(existing);
        return "Product category updated successfully";
    }

    public String delete(UUID id){
        if (!productCategoryRepository.existsById(id)) {
            return "Product category with that id does not exist";
        }
        productCategoryRepository.deleteById(id);
        return "Product category deleted successfully";
    }
    
}
