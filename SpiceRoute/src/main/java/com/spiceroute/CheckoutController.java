
package com.spiceroute;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CheckoutController {

    private final OrderRepository orderRepository;

    public CheckoutController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @GetMapping("/checkout")
    public String checkout() {
        return "checkout";
    }

    @PostMapping("/place-order")
    public String placeOrder(
            @RequestParam String customerName,
            @RequestParam String mobile,
            @RequestParam String address,
            @RequestParam BigDecimal totalAmount) {

        Order order = new Order();

        order.setCustomerName(customerName);
        order.setMobile(mobile);
        order.setAddress(address);
        order.setTotalAmount(totalAmount);
        order.setOrderDate(LocalDateTime.now());

        orderRepository.save(order);

        return "redirect:/order-success";
    }

    @GetMapping("/order-success")
    public String orderSuccess() {
        return "order-success";
    }
}
