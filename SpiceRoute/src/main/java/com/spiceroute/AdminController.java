
package com.spiceroute;

import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AdminController {

    private final OrderRepository orderRepository;

    public AdminController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @GetMapping("/admin")
    public String dashboard(
            @RequestParam(required = false) String keyword,
            Model model,
            HttpSession session) {

        if (!Boolean.TRUE.equals(session.getAttribute("adminLoggedIn"))) {
            return "redirect:/admin-login";
        }

        List<Order> allOrders = orderRepository.findAll();

        BigDecimal revenue = allOrders.stream()
                .map(Order::getTotalAmount)
                .filter(amount -> amount != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        List<Order> filteredOrders = allOrders;

        if (keyword != null && !keyword.trim().isEmpty()) {

            String search = keyword.trim().toLowerCase(Locale.ROOT);

            filteredOrders = allOrders.stream()
                    .filter(order ->
                            String.valueOf(order.getId()).contains(search)
                            || (order.getCustomerName() != null
                                && order.getCustomerName().toLowerCase(Locale.ROOT).contains(search))
                            || (order.getMobile() != null
                                && order.getMobile().contains(search))
                    )
                    .collect(Collectors.toList());
        }

        model.addAttribute("orders", filteredOrders);
        model.addAttribute("totalOrders", allOrders.size());
        model.addAttribute("totalRevenue", revenue);
        model.addAttribute("totalCustomers", allOrders.size());
        model.addAttribute("keyword", keyword);

        return "admin-dashboard";
    }

    @PostMapping("/admin/update-status")
    public String updateStatus(
            @RequestParam Long orderId,
            @RequestParam String status,
            RedirectAttributes redirectAttributes,
            HttpSession session) {

        if (!Boolean.TRUE.equals(session.getAttribute("adminLoggedIn"))) {
            return "redirect:/admin-login";
        }

        if (!List.of("Pending", "Preparing", "Out for Delivery", "Delivered", "Cancelled")
                .contains(status)) {
            redirectAttributes.addFlashAttribute(
                    "message", "Invalid order status!");
            return "redirect:/admin";
        }

        Order order = orderRepository.findById(orderId).orElse(null);

        if (order != null) {
            order.setStatus(status);
            orderRepository.save(order);

            redirectAttributes.addFlashAttribute(
                    "message",
                    "Order status updated successfully!"
            );
        }

        return "redirect:/admin";
    }

    @PostMapping("/admin/delete-order")
    public String deleteOrder(
            @RequestParam Long orderId,
            RedirectAttributes redirectAttributes,
            HttpSession session) {

        if (!Boolean.TRUE.equals(session.getAttribute("adminLoggedIn"))) {
            return "redirect:/admin-login";
        }

        if (orderRepository.existsById(orderId)) {

            orderRepository.deleteById(orderId);

            redirectAttributes.addFlashAttribute(
                    "message",
                    "Order deleted successfully!"
            );

        } else {

            redirectAttributes.addFlashAttribute(
                    "message",
                    "Order not found!"
            );
        }

        return "redirect:/admin";
    }
}
