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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import rw.kessy.stock_management_system.domain.ReceivedItem;
import rw.kessy.stock_management_system.service.ReceivedItemService;

@RestController
@RequestMapping("/api/received-items")
public class ReceivedItemController {
    @Autowired
    private ReceivedItemService receivedItemService;

    @PostMapping("/save")
    public ResponseEntity<String> save(@RequestParam UUID stockOrderId, @RequestBody ReceivedItem receivedItem) {
        String message = receivedItemService.save(stockOrderId, receivedItem);
        if (message.equals("Received item saved successfully")) {
            return new ResponseEntity<>(message, HttpStatus.CREATED);
        } else if (message.equals("The stock order with that id does not exist")) {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/all")
    public ResponseEntity<List<ReceivedItem>> getAll() {
        return new ResponseEntity<>(receivedItemService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable UUID id) {
        Optional<ReceivedItem> found = receivedItemService.getById(id);
        if (found.isPresent()) {
            return new ResponseEntity<>(found.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("The received item with that id does not exist", HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/vendor/{vendorCode}")
    public ResponseEntity<List<ReceivedItem>> getByVendor(@PathVariable String vendorCode) {
        return new ResponseEntity<>(receivedItemService.getByVendorCode(vendorCode), HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        String message = receivedItemService.delete(id);
        if (message.equals("Received item deleted successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        }
    }
}
