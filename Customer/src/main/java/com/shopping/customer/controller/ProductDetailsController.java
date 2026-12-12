
package com.shopping.customer.controller;

import com.shopping.customer.entity.Product;
import com.shopping.customer.repository.ProductRepository;
import com.shopping.customer.repository.CustomerReviewRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class ProductDetailsController {

    private final ProductRepository productRepository;
    private final CustomerReviewRepository reviewRepository;

    public ProductDetailsController(
            ProductRepository productRepository,
            CustomerReviewRepository reviewRepository) {

        this.productRepository = productRepository;
        this.reviewRepository = reviewRepository;
    }

    @GetMapping("/product/{id}")
    public String showProductDetails(
            @PathVariable Long id,
            Model model) {

        Product product = productRepository.findById(id).orElse(null);

        if (product == null) {
            return "redirect:/products";
        }

        Double averageRating =
                reviewRepository.getAverageRating(id);

        long reviewCount =
                reviewRepository.countByProductId(id);

        List<com.shopping.customer.entity.CustomerReview> reviews =
                reviewRepository.findByProductIdOrderByCreatedAtDesc(id);

        model.addAttribute("product", product);
        model.addAttribute("averageRating",
                averageRating == null ? 0.0 : averageRating);
        model.addAttribute("reviewCount", reviewCount);
        model.addAttribute("reviews", reviews);

        return "product-details";
    }
}
