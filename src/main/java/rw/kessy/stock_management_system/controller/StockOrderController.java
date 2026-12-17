package rw.kessy.stock_management_system.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import rw.kessy.stock_management_system.domain.StockOrder;
import rw.kessy.stock_management_system.domain.StockOrderStatus;
import rw.kessy.stock_management_system.service.StockOrderService;

@RestController
@RequestMapping("/api/stock-orders")
public class StockOrderController {
    @Autowired
    private StockOrderService stockOrderService;

    @PostMapping("/save")
    public ResponseEntity<String> save(@RequestBody StockOrder stockOrder) {
        String message = stockOrderService.save(stockOrder);
        if (message.equals("Stock order saved successfully")) {
            return new ResponseEntity<>(message, HttpStatus.CREATED);
        } else if (message.equals("Stock order date cannot be in the past")) {
            return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
        } else {
            return new ResponseEntity<>(message, HttpStatus.CONFLICT);
        }
    }

    @GetMapping("/all")
    public ResponseEntity<List<StockOrder>> getAll() {
        return new ResponseEntity<>(stockOrderService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable UUID id) {
        Optional<StockOrder> found = stockOrderService.getById(id);
        if (found.isPresent()) {
            return new ResponseEntity<>(found.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("The stock order with that id does not exist", HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(@PathVariable UUID id, @RequestBody StockOrder stockOrder) {
        String message = stockOrderService.update(id, stockOrder);
        if (message.equals("Stock order updated successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        String message = stockOrderService.delete(id);
        if (message.equals("Stock order deleted successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        } else if (message.equals("That stock order has received items, delete them first")) {
            return new ResponseEntity<>(message, HttpStatus.CONFLICT);
        } else {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/by-status")
    public ResponseEntity<List<StockOrder>> getByStatus(@RequestParam StockOrderStatus status) {
        return new ResponseEntity<>(stockOrderService.getByStatus(status), HttpStatus.OK);
    }

    @GetMapping("/between")
    public ResponseEntity<List<StockOrder>> getBetween(@RequestParam String start, @RequestParam String end) {
        LocalDate startDate = LocalDate.parse(start);
        LocalDate endDate = LocalDate.parse(end);
        return new ResponseEntity<>(stockOrderService.getBetween(startDate, endDate), HttpStatus.OK);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<String> changeStatus(@PathVariable UUID id, @RequestParam StockOrderStatus status) {
        String message = stockOrderService.changeStatus(id, status);
        if (message.equals("Stock order status updated successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        } else if (message.equals("The stock order with that id does not exist")) {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/stats/by-status")
    public ResponseEntity<List<Object[]>> countPerStatus() {
        return new ResponseEntity<>(stockOrderService.countPerStatus(), HttpStatus.OK);
    }

    @PatchMapping("/cancel-day")
    public ResponseEntity<String> cancelDay(@RequestParam UUID storekeeperId, @RequestParam String date) {
        String message = stockOrderService.cancelDay(storekeeperId, LocalDate.parse(date));
        return new ResponseEntity<>(message, HttpStatus.OK);
    }

    @GetMapping("/page")
    public ResponseEntity<Page<StockOrder>> getPage(@RequestParam int page,
                                                    @RequestParam int size,
                                                    @RequestParam String sort) {
        String[] parts = sort.split(",");
        Sort sorting = Sort.by(parts[0]);
        if (parts.length > 1 && parts[1].equalsIgnoreCase("desc")) {
            sorting = sorting.descending();
        } else {
            sorting = sorting.ascending();
        }
        Pageable pageable = PageRequest.of(page, size, sorting);
        return new ResponseEntity<>(stockOrderService.getPage(pageable), HttpStatus.OK);
    }
}
