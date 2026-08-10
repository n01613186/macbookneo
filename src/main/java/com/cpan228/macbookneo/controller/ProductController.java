package com.cpan228.macbookneo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.cpan228.macbookneo.entity.Chip;
import com.cpan228.macbookneo.entity.Product;
import com.cpan228.macbookneo.entity.ProductCategory;
import com.cpan228.macbookneo.entity.ProductStatus;
import com.cpan228.macbookneo.service.ProductService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Product catalog page
    @GetMapping
    public String listProducts(
            @RequestParam(required = false) ProductCategory category,
            @RequestParam(required = false) Chip chip,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "4") int size,
            @RequestParam(defaultValue = "name") String sort,
            @RequestParam(defaultValue = "asc") String direction,
            Model model) {

        var productPage = productService.getProducts(
                category,
                chip,
                page,
                size,
                sort,
                direction
        );

        model.addAttribute("productPage", productPage);

        model.addAttribute(
                "categories",
                ProductCategory.values()
        );

        model.addAttribute(
                "chips",
                Chip.values()
        );

        model.addAttribute("selectedCategory", category);
        model.addAttribute("selectedChip", chip);

        model.addAttribute("sort", sort);
        model.addAttribute("direction", direction);

        return "products/list";
    }

    // Show Add Product form
    @GetMapping("/new")
    public String showProductForm(Model model) {

        model.addAttribute("product", new Product());
        addFormOptions(model);

        return "products/form";
    }

    // Save new Product
    @PostMapping
    public String createProduct(
            @Valid @ModelAttribute("product") Product product,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            addFormOptions(model);
            return "products/form";
        }

        Product savedProduct = productService.saveProduct(product);

        return "redirect:/products/" + savedProduct.getId();
    }

    // Product Details page
    @GetMapping("/{id}")
    public String productDetails(
            @PathVariable Long id,
            Model model) {

        Product product = productService.getProductById(id);

        model.addAttribute("product", product);

        return "products/details";
    }

    // Options used by the Add Product form
    private void addFormOptions(Model model) {
        model.addAttribute(
                "categories",
                ProductCategory.values()
        );

        model.addAttribute(
                "chips",
                Chip.values()
        );

        model.addAttribute(
                "statuses",
                ProductStatus.values()
        );
    }
}