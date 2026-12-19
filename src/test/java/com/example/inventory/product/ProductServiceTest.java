package com.example.inventory.product;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import java.math.BigDecimal;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class ProductServiceTest {
  @Mock ProductRepository repository;
  @InjectMocks ProductService service;
  @Test void createSavesProductWhenSkuIsUnique(){
    ProductRequest r=new ProductRequest("Laptop","LAP-100",new BigDecimal("65000.00"),8);
    when(repository.existsBySkuIgnoreCase("LAP-100")).thenReturn(false);
    when(repository.save(any(Product.class))).thenAnswer(i->i.getArgument(0));
    Product p=service.create(r);
    assertEquals("Laptop",p.getName()); assertEquals(8,p.getQuantity()); verify(repository).save(any(Product.class));
  }
  @Test void createRejectsDuplicateSku(){
    ProductRequest r=new ProductRequest("Laptop","LAP-100",new BigDecimal("65000.00"),8);
    when(repository.existsBySkuIgnoreCase("LAP-100")).thenReturn(true);
    assertThrows(DuplicateSkuException.class,()->service.create(r)); verify(repository,never()).save(any(Product.class));
  }
  @Test void missingProductThrows(){
    when(repository.findById(99L)).thenReturn(Optional.empty());
    assertThrows(ProductNotFoundException.class,()->service.findById(99L));
  }
}
