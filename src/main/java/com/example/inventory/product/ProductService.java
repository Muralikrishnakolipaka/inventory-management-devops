package com.example.inventory.product;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.ArrayList;

@Service
@Transactional
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Product> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Product findById(long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public Product create(ProductRequest r) {

        if (repository.existsBySkuIgnoreCase(r.sku())) {
            throw new DuplicateSkuException(r.sku());
        }

        return repository.save(
                new Product(r.name(), r.sku(), r.price(), r.quantity())
        );
    }

    public Product update(long id, ProductRequest r) {

        Product p = findById(id);

        repository.findBySkuIgnoreCase(r.sku())
                .filter(x -> !x.getId().equals(id))
                .ifPresent(x -> {
                    throw new DuplicateSkuException(r.sku());
                });

        p.update(r.name(), r.sku(), r.price(), r.quantity());

        return repository.save(p);
    }

    // NEW METHOD: Bulk Product Update

    public List<Product> bulkUpdate(List<BulkProductUpdateRequest> requests) {

        List<Product> updatedProducts = new ArrayList<>();

        for (BulkProductUpdateRequest request : requests) {

            ProductRequest productRequest = new ProductRequest(
                    request.name(),
                    request.sku(),
                    request.price(),
                    request.quantity()
            );

            Product updatedProduct = update(
                    request.id(),
                    productRequest
            );

            updatedProducts.add(updatedProduct);
        }

        return updatedProducts;
    }

    public void delete(long id) {
        repository.delete(findById(id));
    }

    public Product updateStock(long id, int quantity) {

        Product p = findById(id);

        p.changeQuantity(quantity);

        return repository.save(p);
    }

    @Transactional(readOnly = true)
    public List<Product> search(String name) {
        return repository.findByNameContainingIgnoreCase(name);
    }

    @Transactional(readOnly = true)
    public List<Product> lowStock(int threshold) {
        return repository.findByQuantityLessThanEqual(threshold);
    }
}
