
package com.spiceroute;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CustomerProfileController {

    private final CustomerRepository customerRepository;

    public CustomerProfileController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @GetMapping("/customer-profile")
    public String customerProfile(HttpSession session, Model model) {

        Customer loggedInCustomer =
                (Customer) session.getAttribute("customerLoggedIn");

        if (loggedInCustomer == null) {
            return "redirect:/customer-login";
        }

        model.addAttribute("customer", loggedInCustomer);

        return "customer-profile";
    }

    @PostMapping("/customer-profile/update")
    public String updateProfile(
            @RequestParam String name,
            @RequestParam String mobile,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        Customer loggedInCustomer =
                (Customer) session.getAttribute("customerLoggedIn");

        if (loggedInCustomer == null) {
            return "redirect:/customer-login";
        }

        if (name.trim().isEmpty() || mobile.trim().isEmpty()) {
            redirectAttributes.addFlashAttribute(
                    "error", "Name and mobile are required!");
            return "redirect:/customer-profile";
        }

        loggedInCustomer.setName(name.trim());
        loggedInCustomer.setMobile(mobile.trim());

        Customer updatedCustomer =
                customerRepository.save(loggedInCustomer);

        session.setAttribute("customerLoggedIn", updatedCustomer);

        redirectAttributes.addFlashAttribute(
                "success", "Profile updated successfully!");

        return "redirect:/customer-profile";
    }
}
