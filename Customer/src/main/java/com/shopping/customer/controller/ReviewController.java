
package com.shopping.customer.controller;

import com.shopping.customer.entity.Customer;
import com.shopping.customer.entity.CustomerReview;
import com.shopping.customer.repository.CustomerRepository;
import com.shopping.customer.repository.CustomerReviewRepository;
import com.shopping.customer.repository.OrderItemRepository;
import com.shopping.customer.repository.ProductRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class ReviewController {

    private final CustomerReviewRepository reviewRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final OrderItemRepository orderItemRepository;

    public ReviewController(
            CustomerReviewRepository reviewRepository,
            CustomerRepository customerRepository,
            ProductRepository productRepository,
            OrderItemRepository orderItemRepository) {

        this.reviewRepository = reviewRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
        this.orderItemRepository = orderItemRepository;
    }

    @GetMapping("/reviews/{productId}")
    public String showReviews(
            @PathVariable Long productId,
            HttpSession session,
            Model model) {

        if (!productRepository.existsById(productId)) {
            return "redirect:/products";
        }

        Long customerId =
                (Long) session.getAttribute("customerId");

        List<CustomerReview> reviews =
                reviewRepository.findByProductIdOrderByCreatedAtDesc(
                        productId
                );

        model.addAttribute(
                "product",
                productRepository.findById(productId).orElseThrow()
        );

        model.addAttribute("reviews", reviews);

        Double average =
                reviewRepository.getAverageRating(productId);

        model.addAttribute(
                "averageRating",
                average == null ? 0.0 : average
        );

        model.addAttribute(
                "reviewCount",
                reviewRepository.countByProductId(productId)
        );

        if (customerId != null) {

            model.addAttribute(
                    "hasPurchased",
                    orderItemRepository.hasPurchasedProduct(
                            customerId,
                            productId
                    )
            );

            model.addAttribute(
                    "existingReview",
                    reviewRepository
                            .findByCustomerIdAndProductId(
                                    customerId,
                                    productId
                            ).orElse(null)
            );
        }

        return "reviews";
    }

    @PostMapping("/reviews/submit")
    public String submitReview(
            @RequestParam Long productId,
            @RequestParam int rating,
            @RequestParam String comment,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        Long customerId =
                (Long) session.getAttribute("customerId");

        if (customerId == null) {
            return "redirect:/login";
        }

        if (!productRepository.existsById(productId)) {
            return "redirect:/products";
        }

        if (rating < 1 || rating > 5) {
            redirectAttributes.addFlashAttribute(
                    "error",
                    "Please select a rating between 1 and 5."
            );
            return "redirect:/reviews/" + productId;
        }

        if (comment == null ||
                comment.trim().isEmpty() ||
                comment.trim().length() > 1000) {

            redirectAttributes.addFlashAttribute(
                    "error",
                    "Please enter a review between 1 and 1000 characters."
            );
            return "redirect:/reviews/" + productId;
        }

        boolean purchased =
                orderItemRepository.hasPurchasedProduct(
                        customerId,
                        productId
                );

        if (!purchased) {
            redirectAttributes.addFlashAttribute(
                    "error",
                    "You must purchase this product before reviewing it."
            );
            return "redirect:/reviews/" + productId;
        }

        Customer customer =
                customerRepository.findById(customerId).orElse(null);

        if (customer == null) {
            session.invalidate();
            return "redirect:/login";
        }

        CustomerReview review =
                reviewRepository
                        .findByCustomerIdAndProductId(
                                customerId,
                                productId
                        )
                        .orElseGet(CustomerReview::new);

        review.setCustomerId(customerId);
        review.setProductId(productId);
        review.setRating(rating);
        review.setComment(comment.trim());

        reviewRepository.save(review);

        redirectAttributes.addFlashAttribute(
                "success",
                "Your review has been saved!"
        );

        return "redirect:/reviews/" + productId;
    }
}
