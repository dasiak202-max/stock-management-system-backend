package rw.kessy.stock_management_system.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import rw.kessy.stock_management_system.domain.Warehouse;
import rw.kessy.stock_management_system.repository.WarehouseRepository;

@Service
public class WarehouseService {

    @Autowired
    private WarehouseRepository warehouseRepository;

    public String save(Warehouse warehouse) {
        warehouseRepository.save(warehouse);
        return "The Warehouse saved successfully";
    }

    public List<Warehouse> getAll() {
        return warehouseRepository.findAll();
    }

    public Optional<Warehouse> getById(UUID id) {
        return warehouseRepository.findById(id);
    }

    public String update(UUID id, Warehouse newData){
        Optional<Warehouse> found = warehouseRepository.findById(id);
        if (found.isEmpty()) {
            return "Warehouse with that id does not exist";
        } 
        Warehouse existing = found.get();
        existing.setWarehouseNumber(newData.getWarehouseNumber());
        existing.setName(newData.getName());
        warehouseRepository.save(existing);
        return "Warehouse updated successfully";
    }

    public String delete(UUID id){
        if (!warehouseRepository.existsById(id)) {
            return "Warehouse with that id does not exist";
        }
        warehouseRepository.deleteById(id);
        return "Warehouse deleted successfully";
    }

}