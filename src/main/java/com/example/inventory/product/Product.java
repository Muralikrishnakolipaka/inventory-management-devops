package com.example.inventory.product;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
@Entity @Table(name="products")
public class Product {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @Column(nullable=false,length=120) private String name;
  @Column(nullable=false,unique=true,length=60) private String sku;
  @Column(nullable=false,precision=12,scale=2) private BigDecimal price;
  @Column(nullable=false) private int quantity;
  @Column(nullable=false,updatable=false) private Instant createdAt=Instant.now();
  protected Product() {}
  public Product(String name,String sku,BigDecimal price,int quantity) { this.name=name; this.sku=sku; this.price=price; this.quantity=quantity; }
  public Long getId(){return id;} public String getName(){return name;} public String getSku(){return sku;}
  public BigDecimal getPrice(){return price;} public int getQuantity(){return quantity;} public Instant getCreatedAt(){return createdAt;}
  public void update(String name,String sku,BigDecimal price,int quantity){this.name=name;this.sku=sku;this.price=price;this.quantity=quantity;}
  public void changeQuantity(int quantity){if(quantity<0) throw new IllegalArgumentException("Quantity cannot be negative"); this.quantity=quantity;}
}
