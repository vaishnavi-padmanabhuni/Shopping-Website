
package com.shopping.customer.controller;

import com.shopping.customer.entity.WishlistItem;
import com.shopping.customer.repository.WishlistRepository;
import com.shopping.customer.repository.ProductRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Controller
public class WishlistController {

    private final WishlistRepository wishlistRepository;
    private final ProductRepository productRepository;

    public WishlistController(
            WishlistRepository wishlistRepository,
            ProductRepository productRepository) {

        this.wishlistRepository = wishlistRepository;
        this.productRepository = productRepository;
    }

    @GetMapping("/wishlist")
    public String showWishlist(HttpSession session, Model model) {

        Long customerId = (Long) session.getAttribute("customerId");

        if (customerId == null) {
            return "redirect:/login";
        }

        List<WishlistItem> items =
                wishlistRepository.findByCustomerId(customerId);

        var products = items.stream()
                .map(item -> productRepository
                        .findById(item.getProductId())
                        .orElse(null))
                .filter(product -> product != null)
                .collect(Collectors.toList());

        model.addAttribute("products", products);

        return "wishlist";
    }

    @PostMapping("/wishlist/add")
    public String addToWishlist(
            @RequestParam Long productId,
            HttpSession session) {

        Long customerId = (Long) session.getAttribute("customerId");

        if (customerId == null) {
            return "redirect:/login";
        }

        if (!productRepository.existsById(productId)) {
            return "redirect:/products";
        }

        if (wishlistRepository
                .findByCustomerIdAndProductId(customerId, productId)
                .isEmpty()) {

            WishlistItem item = new WishlistItem();

            item.setCustomerId(customerId);
            item.setProductId(productId);

            wishlistRepository.save(item);
        }

        return "redirect:/wishlist";
    }

    @PostMapping("/wishlist/remove")
    public String removeFromWishlist(
            @RequestParam("productId") Long productId,
            HttpSession session) {

        Long customerId = (Long) session.getAttribute("customerId");

        if (customerId == null) {
            return "redirect:/login";
        }

        WishlistItem item = wishlistRepository
                .findByCustomerIdAndProductId(customerId, productId)
                .orElse(null);

        if (item != null) {
            wishlistRepository.delete(item);
        }

        return "redirect:/wishlist";
    }
}
