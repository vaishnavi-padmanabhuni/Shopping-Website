
package com.shopping.customer.controller;

import com.shopping.customer.repository.ProductRepository;
import com.shopping.customer.repository.CustomerReviewRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.HashMap;
import java.util.Map;

@Controller
public class ProductController {

    private final ProductRepository productRepository;
    private final CustomerReviewRepository reviewRepository;

    public ProductController(
            ProductRepository productRepository,
            CustomerReviewRepository reviewRepository) {

        this.productRepository = productRepository;
        this.reviewRepository = reviewRepository;
    }

    @GetMapping("/products")
    public String showProducts(Model model) {

        var products = productRepository.findAll();

        Map<Long, Double> averageRatings = new HashMap<>();
        Map<Long, Long> reviewCounts = new HashMap<>();

        for (var product : products) {

            Double average =
                    reviewRepository.getAverageRating(product.getId());

            Long count =
                    reviewRepository.countByProductId(product.getId());

            averageRatings.put(
                    product.getId(),
                    average == null ? 0.0 : average
            );

            reviewCounts.put(product.getId(), count);
        }

        model.addAttribute("products", products);
        model.addAttribute("averageRatings", averageRatings);
        model.addAttribute("reviewCounts", reviewCounts);

        return "customer-products";
    }
}
