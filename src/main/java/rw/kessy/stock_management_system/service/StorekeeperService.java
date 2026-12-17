package rw.kessy.stock_management_system.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import rw.kessy.stock_management_system.domain.Storekeeper;
import rw.kessy.stock_management_system.repository.StorekeeperRepository;

@Service 
public class StorekeeperService {

    @Autowired 
    private StorekeeperRepository storekeeperRepository;

    public String save(Storekeeper storekeeper) {
        storekeeperRepository.save(storekeeper);
        return "The Storekeeper saved successfully";
    }

    public List<Storekeeper> getAll() {
        return storekeeperRepository.findAll();
    }

    public Optional<Storekeeper> getById(UUID id) {
        return storekeeperRepository.findById(id);
    }

    public String update(UUID id, Storekeeper newData){
        Optional<Storekeeper> found = storekeeperRepository.findById(id);
        if (found.isEmpty()) {
            return "Storekeeper with that id does not exist";
        } 
        Storekeeper existing = found.get();
        existing.setFirstName(newData.getFirstName());
        existing.setLastName(newData.getLastName());
        existing.setPhone(newData.getPhone());
        storekeeperRepository.save(existing);
        return "Storekeeper updated successfully";
    }

    public String delete(UUID id){
        if (!storekeeperRepository.existsById(id)) {
            return "Storekeeper with that id does not exist";
        }
        storekeeperRepository.deleteById(id);
        return "Storekeeper deleted successfully";
    }
    
}


