
package com.spiceroute;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AdminAuthController {

    private static final String ADMIN_USERNAME = "admin";

    // Demo password only
    private static final String ADMIN_PASSWORD = "Spice@123";

    @GetMapping("/admin-login")
    public String loginPage(HttpSession session) {

        if (Boolean.TRUE.equals(session.getAttribute("adminLoggedIn"))) {
            return "redirect:/admin";
        }

        return "admin-login";
    }

    @PostMapping("/admin-login")
    public String login(
            @RequestParam String username,
            @RequestParam String password,
            HttpSession session,
            Model model) {

        if (ADMIN_USERNAME.equals(username) &&
            ADMIN_PASSWORD.equals(password)) {

            session.setAttribute("adminLoggedIn", true);

            return "redirect:/admin";
        }

        model.addAttribute("error", "Invalid username or password!");

        return "admin-login";
    }

    @GetMapping("/change-password")
    public String changePasswordPage(HttpSession session) {

        if (!Boolean.TRUE.equals(session.getAttribute("adminLoggedIn"))) {
            return "redirect:/admin-login";
        }

        return "change-password";
    }

    @PostMapping("/change-password")
    public String changePassword(
            @RequestParam String currentPassword,
            @RequestParam String newPassword,
            @RequestParam String confirmPassword,
            HttpSession session,
            Model model) {

        if (!Boolean.TRUE.equals(session.getAttribute("adminLoggedIn"))) {
            return "redirect:/admin-login";
        }

        if (!ADMIN_PASSWORD.equals(currentPassword)) {
            model.addAttribute("error", "Current password is incorrect!");
            return "change-password";
        }

        if (newPassword.length() < 8) {
            model.addAttribute("error", "New password must have at least 8 characters!");
            return "change-password";
        }

        if (!newPassword.equals(confirmPassword)) {
            model.addAttribute("error", "New password and confirm password do not match!");
            return "change-password";
        }

        model.addAttribute("success",
                "Password validation successful. Permanent password storage will be added next.");

        return "change-password";
    }

    @GetMapping("/admin-logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/admin-login";
    }
}
