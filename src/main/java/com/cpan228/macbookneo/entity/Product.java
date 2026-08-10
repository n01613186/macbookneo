package com.cpan228.macbookneo.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Product name is required.")
    @Size(min = 3, max = 100, message = "Product name must be between 3 and 100 characters.")
    private String name;

    @NotNull(message = "Category is required.")
    @Enumerated(EnumType.STRING)
    private ProductCategory category;

    @NotNull(message = "Chip is required.")
    @Enumerated(EnumType.STRING)
    private Chip chip;

    @NotNull(message = "Screen size is required.")
    @DecimalMin(value = "10.0", message = "Screen size must be at least 10 inches.")
    @DecimalMax(value = "20.0", message = "Screen size must not exceed 20 inches.")
    private Double screenSize;

    @NotNull(message = "Memory is required.")
    @Min(value = 8, message = "Memory must be at least 8 GB.")
    @Max(value = 128, message = "Memory must not exceed 128 GB.")
    private Integer memoryGb;

    @NotNull(message = "Storage is required.")
    @Min(value = 128, message = "Storage must be at least 128 GB.")
    @Max(value = 8192, message = "Storage must not exceed 8192 GB.")
    private Integer storageGb;

    @NotNull(message = "Price is required.")
    @DecimalMin(value = "0.01", message = "Price must be greater than $0.")
    @Column(precision = 10, scale = 2)
    private BigDecimal price;

    @NotNull(message = "Stock quantity is required.")
    @Min(value = 0, message = "Stock quantity cannot be negative.")
    private Integer stockQuantity;

    @NotNull(message = "Product status is required.")
    @Enumerated(EnumType.STRING)
    private ProductStatus status;

    @NotBlank(message = "Description is required.")
    @Size(min = 10, max = 1500, message = "Description must be between 10 and 1500 characters.")
    @Column(length = 1500)
    private String description;

    private LocalDateTime createdAt;

    @PrePersist
    public void setCreatedAt() {
        createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ProductCategory getCategory() {
        return category;
    }

    public void setCategory(ProductCategory category) {
        this.category = category;
    }

    public Chip getChip() {
        return chip;
    }

    public void setChip(Chip chip) {
        this.chip = chip;
    }

    public Double getScreenSize() {
        return screenSize;
    }

    public void setScreenSize(Double screenSize) {
        this.screenSize = screenSize;
    }

    public Integer getMemoryGb() {
        return memoryGb;
    }

    public void setMemoryGb(Integer memoryGb) {
        this.memoryGb = memoryGb;
    }

    public Integer getStorageGb() {
        return storageGb;
    }

    public void setStorageGb(Integer storageGb) {
        this.storageGb = storageGb;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public ProductStatus getStatus() {
        return status;
    }

    public void setStatus(ProductStatus status) {
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}