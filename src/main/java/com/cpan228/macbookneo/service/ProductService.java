package com.cpan228.macbookneo.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.cpan228.macbookneo.entity.Chip;
import com.cpan228.macbookneo.entity.Product;
import com.cpan228.macbookneo.entity.ProductCategory;
import com.cpan228.macbookneo.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Product not found with ID: " + id
                        )
                );
    }

    public Product saveProduct(Product product) {
    return productRepository.save(product);
}

public void deleteProduct(Long id) {
    productRepository.deleteById(id);
    }

    public Page<Product> getProducts(
            ProductCategory category,
            Chip chip,
            int page,
            int size,
            String sortField,
            String direction) {

        // Only allow fields we explicitly support.
        String safeSortField = switch (sortField) {
            case "name" -> "name";
            case "price" -> "price";
            case "createdAt" -> "createdAt";
            default -> "name";
        };

        Sort.Direction sortDirection =
                direction.equalsIgnoreCase("desc")
                        ? Sort.Direction.DESC
                        : Sort.Direction.ASC;

        Sort sort = Sort.by(sortDirection, safeSortField);

        Pageable pageable = PageRequest.of(page, size, sort);

        return productRepository.findFilteredProducts(
                category,
                chip,
                pageable
        );
    }
}