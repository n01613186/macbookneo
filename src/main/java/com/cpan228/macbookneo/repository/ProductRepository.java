package com.cpan228.macbookneo.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.cpan228.macbookneo.entity.Chip;
import com.cpan228.macbookneo.entity.Product;
import com.cpan228.macbookneo.entity.ProductCategory;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("""
        SELECT p FROM Product p
        WHERE (:category IS NULL OR p.category = :category)
        AND (:chip IS NULL OR p.chip = :chip)
        """)
    Page<Product> findFilteredProducts(
            @Param("category") ProductCategory category,
            @Param("chip") Chip chip,
            Pageable pageable
    );
}