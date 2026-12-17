package rw.kessy.stock_management_system.controller;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;

import rw.kessy.stock_management_system.domain.Storekeeper;
import rw.kessy.stock_management_system.service.StorekeeperService;
import rw.kessy.stock_management_system.domain.Vendor;
import rw.kessy.stock_management_system.service.VendorService;

@RestController
@RequestMapping("/api/vendors")
public class VendorController {
    @Autowired
    private VendorService vendorService;

    @PostMapping("/save")
    public ResponseEntity<String> save(@RequestBody Vendor vendor) {
        String message = vendorService.save(vendor);
        return new ResponseEntity<>(message, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Vendor>> getAll() {
        return new ResponseEntity<>(vendorService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable UUID id) {
        Optional<Vendor> found = vendorService.getById(id);
        if (found.isPresent()) {
            return new ResponseEntity<>(found.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("The vendor with that id does not exist", HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(@PathVariable UUID id, @RequestBody Vendor vendor) {
        String message = vendorService.update(id, vendor);
        if (message.equals("Vendor updated successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        String message = vendorService.delete(id);
        if (message.equals("Vendor deleted successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        }
    }

    @Autowired
    private StorekeeperService storekeeperService;

    @GetMapping("/by-company-name")
    public ResponseEntity<List<Vendor>> getByCompanyName(@RequestParam String companyName) {
        return new ResponseEntity<>(vendorService.getByCompanyName(companyName), HttpStatus.OK);
    }

    @GetMapping("/of-storekeeper/{storekeeperId}")
    public ResponseEntity<?> getVendorsOfStorekeeper(@PathVariable UUID storekeeperId) {
        Optional<Storekeeper> found = storekeeperService.getById(storekeeperId);
        if (found.isPresent()) {
            return new ResponseEntity<>(vendorService.getVendorsOfStorekeeper(storekeeperId), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("The storekeeper with that id does not exist", HttpStatus.NOT_FOUND);
        }
    }
}
