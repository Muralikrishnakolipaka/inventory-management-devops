package com.example.inventory.product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface ProductRepository extends JpaRepository<Product,Long> {
  Optional<Product> findBySkuIgnoreCase(String sku);
  List<Product> findByNameContainingIgnoreCase(String name);
  List<Product> findByQuantityLessThanEqual(int threshold);
  boolean existsBySkuIgnoreCase(String sku);
}
