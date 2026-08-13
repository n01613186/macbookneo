package com.cpan228.macbookneo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.cpan228.macbookneo.entity.Chip;
import com.cpan228.macbookneo.entity.Product;
import com.cpan228.macbookneo.entity.ProductCategory;
import com.cpan228.macbookneo.entity.ProductStatus;
import com.cpan228.macbookneo.service.ProductService;
import com.cpan228.macbookneo.service.UserService;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final ProductService productService;
    private final UserService userService;

    public AdminController(
            ProductService productService,
            UserService userService) {

        this.productService = productService;
        this.userService = userService;
    }

    @GetMapping
    public String adminDashboard(Model model) {

        model.addAttribute(
                "products",
                productService.getAllProducts()
        );

        model.addAttribute(
                "users",
                userService.getAllUsers()
        );

        return "admin/index";
    }

    @GetMapping("/products/{id}/edit")
    public String showEditProduct(
            @PathVariable Long id,
            Model model) {

        Product product =
                productService.getProductById(id);

        model.addAttribute("product", product);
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

        return "admin/edit-product";
    }

    @PostMapping("/products/{id}/edit")
    public String updateProduct(
            @PathVariable Long id,
            Product product) {

        product.setId(id);

        productService.saveProduct(product);

        return "redirect:/admin";
    }

    @PostMapping("/products/{id}/delete")
    public String deleteProduct(
            @PathVariable Long id) {

        productService.deleteProduct(id);

        return "redirect:/admin";
    }
}