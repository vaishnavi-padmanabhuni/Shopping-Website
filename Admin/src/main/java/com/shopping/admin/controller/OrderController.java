
package com.shopping.admin.controller;

import com.shopping.admin.entity.CustomerOrder;
import com.shopping.admin.repository.OrderRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@Controller
public class OrderController {

    private final OrderRepository orderRepository;

    public OrderController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @GetMapping("/orders")
    public String viewOrders(Model model) {

        List<CustomerOrder> orders =
                orderRepository.findAllByOrderByOrderDateDesc();

        model.addAttribute("orders", orders);

        return "orders";
    }

    @PostMapping("/orders/update-status")
    public String updateStatus(
            @RequestParam Long orderId,
            @RequestParam String status) {

        List<String> allowedStatuses = Arrays.asList(
                "Pending",
                "Shipped",
                "Delivered",
                "Cancelled"
        );

        if (!allowedStatuses.contains(status)) {
            return "redirect:/orders";
        }

        CustomerOrder order =
                orderRepository.findById(orderId).orElse(null);

        if (order != null) {
            order.setStatus(status);
            orderRepository.save(order);
        }

        return "redirect:/orders";
    }
}
