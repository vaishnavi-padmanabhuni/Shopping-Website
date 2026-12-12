
package com.shopping.customer.controller;

import com.shopping.customer.entity.Customer;
import com.shopping.customer.repository.CustomerRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ProfileController {

    @Autowired
    private CustomerRepository customerRepository;

    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    @GetMapping("/profile")
    public String showProfile(HttpSession session, Model model) {

        Long customerId = (Long) session.getAttribute("customerId");

        if (customerId == null) {
            return "redirect:/login";
        }

        Customer customer = customerRepository
                .findById(customerId).orElse(null);

        if (customer == null) {
            session.invalidate();
            return "redirect:/login";
        }

        model.addAttribute("customer", customer);

        return "profile";
    }

    @PostMapping("/profile/update")
    public String updateProfile(
            @RequestParam String name,
            @RequestParam String email,
            HttpSession session,
            Model model) {

        Long customerId = (Long) session.getAttribute("customerId");

        if (customerId == null) {
            return "redirect:/login";
        }

        Customer customer = customerRepository
                .findById(customerId).orElse(null);

        if (customer == null) {
            session.invalidate();
            return "redirect:/login";
        }

        name = name.trim();
        email = email.trim();

        if (name.isEmpty() || email.isEmpty()) {
            model.addAttribute("profileError",
                    "Name and email cannot be empty.");
            model.addAttribute("customer", customer);
            return "profile";
        }

        if (customerRepository.existsByEmailAndIdNot(email, customerId)) {
            model.addAttribute("profileError",
                    "This email is already used by another account.");
            model.addAttribute("customer", customer);
            return "profile";
        }

        customer.setName(name);
        customer.setEmail(email);

        customerRepository.save(customer);

        session.setAttribute("customerName", name);
        session.setAttribute("customerEmail", email);

        model.addAttribute("profileSuccess",
                "Profile updated successfully!");

        model.addAttribute("customer", customer);

        return "profile";
    }

    @PostMapping("/profile/change-password")
    public String changePassword(
            @RequestParam String currentPassword,
            @RequestParam String newPassword,
            @RequestParam String confirmPassword,
            HttpSession session,
            Model model) {

        Long customerId = (Long) session.getAttribute("customerId");

        if (customerId == null) {
            return "redirect:/login";
        }

        Customer customer = customerRepository
                .findById(customerId).orElse(null);

        if (customer == null) {
            session.invalidate();
            return "redirect:/login";
        }

        if (!passwordEncoder.matches(
                currentPassword, customer.getPassword())) {

            model.addAttribute("passwordError",
                    "Current password is incorrect.");

        } else if (newPassword.length() < 6) {

            model.addAttribute("passwordError",
                    "New password must contain at least 6 characters.");

        } else if (!newPassword.equals(confirmPassword)) {

            model.addAttribute("passwordError",
                    "New passwords do not match.");

        } else {

            customer.setPassword(
                    passwordEncoder.encode(newPassword));

            customerRepository.save(customer);

            model.addAttribute("passwordSuccess",
                    "Password changed successfully!");
        }

        model.addAttribute("customer", customer);

        return "profile";
    }
}
