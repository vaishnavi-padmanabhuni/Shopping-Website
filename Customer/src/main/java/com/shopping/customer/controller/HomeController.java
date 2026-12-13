
package com.shopping.customer.controller;

import com.shopping.customer.entity.Product;
import com.shopping.customer.repository.ProductRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    private final ProductRepository productRepository;

    public HomeController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("/")
    public String home(Model model) {

        List<Product> products = productRepository.findAll();

        model.addAttribute("products", products);

        return "index";
    }

    @GetMapping("/cart")
    public String showCart() {
        return "cart";
    }
}
