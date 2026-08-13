package com.cpan228.macbookneo.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalControllerAdvice {

    @ModelAttribute
    public void addCurrentUser(Model model) {

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        boolean loggedIn =
                authentication != null
                && authentication.isAuthenticated()
                && !"anonymousUser".equals(
                        authentication.getPrincipal()
                );

        model.addAttribute("loggedIn", loggedIn);

        model.addAttribute("isAdmin", false);
        model.addAttribute("isStaff", false);
        model.addAttribute("isCustomer", false);

        if (loggedIn) {

            model.addAttribute(
                    "currentUsername",
                    authentication.getName()
            );

            boolean isAdmin =
                    authentication.getAuthorities()
                            .stream()
                            .anyMatch(authority ->
                                    authority.getAuthority()
                                            .equals("ROLE_ADMIN")
                            );

            boolean isStaff =
                    authentication.getAuthorities()
                            .stream()
                            .anyMatch(authority ->
                                    authority.getAuthority()
                                            .equals("ROLE_STAFF")
                            );

            boolean isCustomer =
                    authentication.getAuthorities()
                            .stream()
                            .anyMatch(authority ->
                                    authority.getAuthority()
                                            .equals("ROLE_CUSTOMER")
                            );

            model.addAttribute("isAdmin", isAdmin);
            model.addAttribute("isStaff", isStaff);
            model.addAttribute("isCustomer", isCustomer);
        }
    }
}