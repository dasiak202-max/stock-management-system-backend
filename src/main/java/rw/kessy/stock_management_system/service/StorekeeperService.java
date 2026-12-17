package rw.kessy.stock_management_system.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import rw.kessy.stock_management_system.domain.ProductCategory;
import rw.kessy.stock_management_system.domain.Storekeeper;
import rw.kessy.stock_management_system.domain.Warehouse;
import rw.kessy.stock_management_system.repository.ProductCategoryRepository;
import rw.kessy.stock_management_system.repository.StorekeeperRepository;
import rw.kessy.stock_management_system.repository.WarehouseRepository;

@Service
public class StorekeeperService {
    @Autowired
    private StorekeeperRepository storekeeperRepository;

    @Autowired
    private ProductCategoryRepository productCategoryRepository;

    @Autowired
    private WarehouseRepository warehouseRepository;

    public String save(Storekeeper storekeeper) {
        storekeeperRepository.save(storekeeper);
        return "Storekeeper saved successfully";
    }

    public List<Storekeeper> getAll() {
        return storekeeperRepository.findAll();
    }

    public Optional<Storekeeper> getById(UUID id) {
        return storekeeperRepository.findById(id);
    }

    public String update(UUID id, Storekeeper newStorekeeper) {
        Optional<Storekeeper> found = storekeeperRepository.findById(id);
        if (found.isPresent()) {
            Storekeeper existing = found.get();
            existing.setFirstName(newStorekeeper.getFirstName());
            existing.setLastName(newStorekeeper.getLastName());
            existing.setPhone(newStorekeeper.getPhone());
            storekeeperRepository.save(existing);
            return "Storekeeper updated successfully";
        } else {
            return "The storekeeper with that id does not exist";
        }
    }

    public String delete(UUID id) {
        if (storekeeperRepository.existsById(id)) {
            storekeeperRepository.deleteById(id);
            return "Storekeeper deleted successfully";
        } else {
            return "The storekeeper with that id does not exist";
        }
    }

    public List<Storekeeper> getByProductCategoryName(String name) {
        return storekeeperRepository.findByProductCategoryName(name);
    }

    public String addProductCategory(UUID storekeeperId, UUID productCategoryId) {
        Optional<Storekeeper> foundStorekeeper = storekeeperRepository.findById(storekeeperId);
        if (foundStorekeeper.isEmpty()) {
            return "The storekeeper with that id does not exist";
        }
        Optional<ProductCategory> foundCategory = productCategoryRepository.findById(productCategoryId);
        if (foundCategory.isEmpty()) {
            return "That product category does not exist";
        }
        Storekeeper storekeeper = foundStorekeeper.get();
        ProductCategory category = foundCategory.get();
        if (storekeeper.getProductCategories().contains(category)) {
            return "The storekeeper already has that product category";
        }
        storekeeper.getProductCategories().add(category);
        storekeeperRepository.save(storekeeper);
        return "Product category added to the storekeeper";
    }

    public String changeWarehouse(UUID storekeeperId, int warehouseNumber) {
        Optional<Storekeeper> foundStorekeeper = storekeeperRepository.findById(storekeeperId);
        if (foundStorekeeper.isEmpty()) {
            return "The storekeeper with that id does not exist";
        }
        Optional<Warehouse> foundWarehouse = warehouseRepository.findByWarehouseNumber(warehouseNumber);
        if (foundWarehouse.isEmpty()) {
            return "The warehouse with that warehouseNumber does not exist";
        }
        Warehouse warehouse = foundWarehouse.get();
        if (storekeeperRepository.existsByWarehouse(warehouse)) {
            return "That warehouse is taken by another storekeeper";
        }
        Storekeeper storekeeper = foundStorekeeper.get();
        storekeeper.setWarehouse(warehouse);
        storekeeperRepository.save(storekeeper);
        return "Warehouse changed successfully";
    }
}
