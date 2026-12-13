
package com.shopping.customer.controller;

import com.shopping.customer.entity.*;
import com.shopping.customer.repository.*;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
public class OrderController {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderRepository orderRepository;

    @GetMapping("/checkout")
    public String checkout(HttpSession session) {
        if (session.getAttribute("customerId") == null) {
            return "redirect:/login";
        }
        return "checkout";
    }

    @PostMapping("/orders/place")
    @ResponseBody
    @Transactional
    public ResponseEntity<?> placeOrder(
            @RequestBody OrderRequest request,
            HttpSession session) {

        Long customerId =
                (Long) session.getAttribute("customerId");

        if (customerId == null) {
            return ResponseEntity.status(401)
                    .body(Map.of("message", "Please login first."));
        }

        if (request.getAddress() == null ||
                request.getAddress().trim().isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Enter your delivery address."));
        }

        if (request.getItems() == null ||
                request.getItems().isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Your cart is empty."));
        }

        Customer customer = customerRepository
                .findById(customerId).orElse(null);

        if (customer == null) {
            session.invalidate();
            return ResponseEntity.status(401)
                    .body(Map.of("message", "Customer account not found."));
        }

        CustomerOrder order = new CustomerOrder();
        order.setCustomer(customer);
        order.setAddress(request.getAddress().trim());

        double total = 0;

        for (OrderItemRequest requestedItem : request.getItems()) {

            if (requestedItem.getProductId() == null ||
                    requestedItem.getQuantity() == null ||
                    requestedItem.getQuantity() < 1 ||
                    requestedItem.getQuantity() > 100) {
                return ResponseEntity.badRequest()
                        .body(Map.of("message", "Invalid cart item."));
            }

            Product product = productRepository
                    .findById(requestedItem.getProductId())
                    .orElse(null);

            if (product == null) {
                return ResponseEntity.badRequest()
                        .body(Map.of("message", "A product no longer exists."));
            }

            OrderItem item = new OrderItem();
            item.setProductId(product.getId());
            item.setProductName(product.getName());
            item.setPrice(product.getPrice());
            item.setQuantity(requestedItem.getQuantity());
            item.setImageUrl(product.getImageUrl());

            order.addItem(item);

            total += product.getPrice() * requestedItem.getQuantity();
        }

        order.setTotalAmount(total);

        CustomerOrder savedOrder = orderRepository.save(order);

        return ResponseEntity.ok(Map.of(
                "message", "Order placed successfully!",
                "orderId", savedOrder.getId()
        ));
    }

    @GetMapping("/my-orders")
    public String myOrders(HttpSession session, Model model) {

        Long customerId =
                (Long) session.getAttribute("customerId");

        if (customerId == null) {
            return "redirect:/login";
        }

        List<CustomerOrder> orders =
                orderRepository
                .findByCustomerIdOrderByOrderDateDesc(customerId);

        model.addAttribute("orders", orders);

        return "my-orders";
    }

    public static class OrderRequest {
        private String address;
        private List<OrderItemRequest> items;

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public List<OrderItemRequest> getItems() {
            return items;
        }

        public void setItems(List<OrderItemRequest> items) {
            this.items = items;
        }
    }

    public static class OrderItemRequest {
        private Long productId;
        private Integer quantity;

        public Long getProductId() {
            return productId;
        }

        public void setProductId(Long productId) {
            this.productId = productId;
        }

        public Integer getQuantity() {
            return quantity;
        }

        public void setQuantity(Integer quantity) {
            this.quantity = quantity;
        }
    }
@GetMapping("/order-success")
public String orderSuccess(
        @RequestParam Long id,
        HttpSession session,
        Model model) {

    Long customerId =
            (Long) session.getAttribute("customerId");

    if (customerId == null) {
        return "redirect:/login";
    }

    CustomerOrder order = orderRepository.findById(id).orElse(null);

    if (order == null ||
            !order.getCustomer().getId().equals(customerId)) {
        return "redirect:/my-orders";
    }

    model.addAttribute("orderId", order.getId());

    return "order-success";
}
}
