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

import rw.kessy.stock_management_system.domain.Vendor;
import rw.kessy.stock_management_system.service.VendorService;

@RestController
@RequestMapping("/api/vendors")
public class VendorController {

    @Autowired
    private VendorService vendorService;

    // POST /api/vendors/save
    @PostMapping("/save")
    public ResponseEntity<String> save(@RequestBody Vendor vendor) {
        String message = vendorService.save(vendor);
        return new ResponseEntity<>(message, HttpStatus.CREATED);
    }

    // GET /api/vendors/all
    @GetMapping("/all")
    public ResponseEntity<List<Vendor>> getAll() {
        return new ResponseEntity<>(vendorService.getAll(), HttpStatus.OK);
    }

    // GET /api/vendors/{id}
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable UUID id) {
        Optional<Vendor> found = vendorService.getById(id);
        if (found.isPresent()) {
            return new ResponseEntity<>(found.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("The vendor with that id does not exist", HttpStatus.NOT_FOUND);
        }
    }

    // PUT /api/vendors/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(@PathVariable UUID id, @RequestBody Vendor vendor) {
        String message = vendorService.update(id, vendor);
        if (message.equals("Vendor updated successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        }
    }

    // DELETE /api/vendors/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        String message = vendorService.delete(id);
        if (message.equals("Vendor deleted successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        }
    }
}