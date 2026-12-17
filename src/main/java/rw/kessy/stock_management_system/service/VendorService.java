package rw.kessy.stock_management_system.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import rw.kessy.stock_management_system.domain.Vendor;
import rw.kessy.stock_management_system.repository.VendorRepository;

@Service
public class VendorService {

    @Autowired
    private VendorRepository vendorRepository;

    // CREATE
    public String save(Vendor vendor) {
        vendorRepository.save(vendor);
        return "Vendor saved successfully";
    }

    // READ all
    public List<Vendor> getAll() {
        return vendorRepository.findAll();
    }

    // READ one
    public Optional<Vendor> getById(UUID id) {
        return vendorRepository.findById(id);
    }

    // UPDATE
    public String update(UUID id, Vendor newVendor) {
        Optional<Vendor> found = vendorRepository.findById(id);
        if (found.isPresent()) {
            Vendor existing = found.get();
            existing.setCompanyName(newVendor.getCompanyName());
            existing.setContactName(newVendor.getContactName());
            existing.setVendorCode(newVendor.getVendorCode());
            existing.setPhone(newVendor.getPhone());
            existing.setEmail(newVendor.getEmail());
            vendorRepository.save(existing);
            return "Vendor updated successfully";
        } else {
            return "The vendor with that id does not exist";
        }
    }

    // DELETE
    public String delete(UUID id) {
        if (vendorRepository.existsById(id)) {
            vendorRepository.deleteById(id);
            return "Vendor deleted successfully";
        } else {
            return "The vendor with that id does not exist";
        }
    }
}