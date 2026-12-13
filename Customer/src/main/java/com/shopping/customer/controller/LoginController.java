
package com.shopping.customer.controller;

import com.shopping.customer.entity.Customer;
import com.shopping.customer.repository.CustomerRepository;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {

    @Autowired
    private CustomerRepository customerRepository;

    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String loginCustomer(
            @RequestParam String email,
            @RequestParam String password,
            HttpServletRequest request,
            HttpSession session,
            Model model) {

        Customer customer = customerRepository
                .findByEmail(email)
                .orElse(null);

        if (customer == null ||
                !passwordEncoder.matches(
                        password, customer.getPassword())) {

            model.addAttribute("error",
                    "Invalid email or password!");

            return "login";
        }

        request.changeSessionId();

        session.setAttribute("customerId", customer.getId());
        session.setAttribute("customerName", customer.getName());
        session.setAttribute("customerEmail", customer.getEmail());

        return "redirect:/";
    }

    @PostMapping("/logout")
    public String logoutCustomer(HttpSession session) {

        session.invalidate();

        return "redirect:/login";
    }
}
