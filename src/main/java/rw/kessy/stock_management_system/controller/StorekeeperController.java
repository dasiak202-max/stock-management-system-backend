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
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestParam;
import rw.kessy.stock_management_system.domain.Storekeeper;
import rw.kessy.stock_management_system.service.StorekeeperService;

@RestController
@RequestMapping("/api/storekeepers")
public class StorekeeperController {
    @Autowired
    private StorekeeperService storekeeperService;

    @PostMapping("/save")
    public ResponseEntity<String> save(@RequestBody Storekeeper storekeeper) {
        String message = storekeeperService.save(storekeeper);
        return new ResponseEntity<>(message, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Storekeeper>> getAll() {
        return new ResponseEntity<>(storekeeperService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable UUID id) {
        Optional<Storekeeper> found = storekeeperService.getById(id);
        if (found.isPresent()) {
            return new ResponseEntity<>(found.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("The storekeeper with that id does not exist", HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(@PathVariable UUID id, @RequestBody Storekeeper storekeeper) {
        String message = storekeeperService.update(id, storekeeper);
        if (message.equals("Storekeeper updated successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        String message = storekeeperService.delete(id);
        if (message.equals("Storekeeper deleted successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/by-product-category")
    public ResponseEntity<List<Storekeeper>> getByProductCategory(@RequestParam String name) {
        return new ResponseEntity<>(storekeeperService.getByProductCategoryName(name), HttpStatus.OK);
    }

    @PutMapping("/{storekeeperId}/product-categories/{productCategoryId}")
    public ResponseEntity<String> addProductCategory(@PathVariable UUID storekeeperId,
                                                     @PathVariable UUID productCategoryId) {
        String message = storekeeperService.addProductCategory(storekeeperId, productCategoryId);
        if (message.equals("Product category added to the storekeeper")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        } else if (message.equals("The storekeeper already has that product category")) {
            return new ResponseEntity<>(message, HttpStatus.CONFLICT);
        } else {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        }
    }

    @PatchMapping("/{storekeeperId}/warehouse")
    public ResponseEntity<String> changeWarehouse(@PathVariable UUID storekeeperId,
                                                  @RequestParam int warehouseNumber) {
        String message = storekeeperService.changeWarehouse(storekeeperId, warehouseNumber);
        if (message.equals("Warehouse changed successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        } else if (message.equals("That warehouse is taken by another storekeeper")) {
            return new ResponseEntity<>(message, HttpStatus.CONFLICT);
        } else {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        }
    }
}
