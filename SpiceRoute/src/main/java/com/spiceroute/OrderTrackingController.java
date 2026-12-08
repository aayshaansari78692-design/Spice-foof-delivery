
package com.spiceroute;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class OrderTrackingController {

    private final OrderRepository orderRepository;

    public OrderTrackingController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @GetMapping("/track-order")
    public String trackOrder() {
        return "track-order";
    }

    @PostMapping("/track-order")
    public String searchOrders(
            @RequestParam String mobile,
            Model model) {

        List<Order> orders =
                orderRepository.findByMobileOrderByOrderDateDesc(mobile);

        model.addAttribute("orders", orders);
        model.addAttribute("mobile", mobile);
        model.addAttribute("searched", true);

        return "track-order";
    }
}
