
package com.spiceroute;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;

@Controller
public class CustomerAuthController {

    private final CustomerRepository customerRepository;

    public CustomerAuthController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @GetMapping("/customer-register")
    public String registerPage(Model model) {

        model.addAttribute("customer", new Customer());

        return "customer-register";
    }

    @PostMapping("/customer-register")
    public String registerCustomer(
            @ModelAttribute Customer customer,
            RedirectAttributes redirectAttributes) {

        if (customerRepository.existsByEmail(customer.getEmail())) {

            redirectAttributes.addFlashAttribute(
                    "error", "Email already registered!"
            );

            return "redirect:/customer-register";
        }

        customerRepository.save(customer);

        redirectAttributes.addFlashAttribute(
                "success", "Registration successful! Please login."
        );

        return "redirect:/customer-login";
    }

    @GetMapping("/customer-login")
    public String loginPage() {

        return "customer-login";
    }

    @PostMapping("/customer-login")
    public String loginCustomer(
            @RequestParam String email,
            @RequestParam String password,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        Customer customer = customerRepository.findByEmail(email)
                .orElse(null);

        if (customer != null &&
                customer.getPassword().equals(password)) {

            session.setAttribute("customerLoggedIn", customer);

            // Login successful: Open My Profile page
            return "redirect:/customer-profile";
        }

        redirectAttributes.addFlashAttribute(
                "error", "Invalid email or password!"
        );

        return "redirect:/customer-login";
    }

    @GetMapping("/customer-logout")
    public String logout(HttpSession session) {

        session.removeAttribute("customerLoggedIn");

        return "redirect:/";
    }
}
