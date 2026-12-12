
package com.shopping.admin.controller;

import com.shopping.admin.entity.CustomerReview;
import com.shopping.admin.repository.CustomerReviewRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class ReviewController {

    private final CustomerReviewRepository reviewRepository;

    public ReviewController(
            CustomerReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    @GetMapping("/reviews")
    public String showReviews(Model model) {

        List<CustomerReview> reviews =
                reviewRepository.findAllByOrderByCreatedAtDesc();

        model.addAttribute("reviews", reviews);

        return "reviews";
    }

    @PostMapping("/reviews/delete")
    public String deleteReview(
            @RequestParam Long reviewId,
            RedirectAttributes redirectAttributes) {

        if (!reviewRepository.existsById(reviewId)) {
            redirectAttributes.addFlashAttribute(
                    "error", "Review not found."
            );
            return "redirect:/reviews";
        }

        reviewRepository.deleteById(reviewId);

        redirectAttributes.addFlashAttribute(
                "success", "Review deleted successfully."
        );

        return "redirect:/reviews";
    }
}
