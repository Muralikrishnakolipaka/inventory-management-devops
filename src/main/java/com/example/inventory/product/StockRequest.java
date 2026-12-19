package com.example.inventory.product;
import jakarta.validation.constraints.Min;
public record StockRequest(@Min(0) int quantity) {}
