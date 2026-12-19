package com.example.inventory.product;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public List<Product> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Product findById(@PathVariable long id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product create(@Valid @RequestBody ProductRequest r) {
        return service.create(r);
    }

    @PutMapping("/{id}")
    public Product update(
            @PathVariable long id,
            @Valid @RequestBody ProductRequest r) {
        return service.update(id, r);
    }

    // NEW API: Bulk Product Update

    @PutMapping("/bulk")
    public List<Product> bulkUpdate(
            @Valid @RequestBody List<@Valid BulkProductUpdateRequest> requests) {
        return service.bulkUpdate(requests);
    }

    @PatchMapping("/{id}/stock")
    public Product stock(
            @PathVariable long id,
            @Valid @RequestBody StockRequest r) {
        return service.updateStock(id, r.quantity());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable long id) {
        service.delete(id);
    }

    @GetMapping("/search")
    public List<Product> search(@RequestParam String name) {
        return service.search(name);
    }

    @GetMapping("/low-stock")
    public List<Product> lowStock(
            @RequestParam(defaultValue = "5")
            @Min(0) int threshold) {
        return service.lowStock(threshold);
    }
}
