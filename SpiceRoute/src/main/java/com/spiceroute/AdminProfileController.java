
package com.spiceroute;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AdminProfileController {

    @GetMapping("/admin-profile")
    public String profile(HttpSession session, Model model) {

        if (!Boolean.TRUE.equals(session.getAttribute("adminLoggedIn"))) {
            return "redirect:/admin-login";
        }

        model.addAttribute("adminName", "Administrator");
        model.addAttribute("adminEmail", "admin@spiceroute.com");
        model.addAttribute("adminUsername", "admin");

        return "admin-profile";
    }

    @PostMapping("/admin-profile/update")
    public String updateProfile(
            @RequestParam String adminName,
            @RequestParam String adminEmail,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        if (!Boolean.TRUE.equals(session.getAttribute("adminLoggedIn"))) {
            return "redirect:/admin-login";
        }

        session.setAttribute("adminName", adminName);
        session.setAttribute("adminEmail", adminEmail);

        redirectAttributes.addFlashAttribute(
                "message",
                "Profile updated successfully!"
        );

        return "redirect:/admin-profile";
    }
}
