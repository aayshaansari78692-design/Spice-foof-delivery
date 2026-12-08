
package com.spiceroute;

import java.util.List;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CustomerOrdersController {

    private final OrderRepository orderRepository;

    public CustomerOrdersController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @GetMapping("/my-orders")
    public String myOrders(HttpSession session, Model model) {

        Customer customer =
                (Customer) session.getAttribute("customerLoggedIn");

        if (customer == null) {
            return "redirect:/customer-login";
        }

        List<Order> orders =
                orderRepository.findByMobileOrderByOrderDateDesc(
                        customer.getMobile()
                );

        model.addAttribute("orders", orders);
        model.addAttribute("customer", customer);

        return "my-orders";
    }
}
