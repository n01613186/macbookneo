package com.cpan228.macbookneo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.cpan228.macbookneo.entity.User;
import com.cpan228.macbookneo.service.UserService;

import jakarta.validation.Valid;

@Controller
public class RegistrationController {

    private final UserService userService;

    public RegistrationController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {

        model.addAttribute("user", new User());

        return "register";
    }

    @PostMapping("/register")
    public String registerUser(
            @Valid User user,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return "register";
        }

        try {

            userService.registerCustomer(user);

        } catch (IllegalArgumentException exception) {

            bindingResult.reject(
                    "registrationError",
                    exception.getMessage()
            );

            return "register";
        }

        return "redirect:/login?registered";
    }
}