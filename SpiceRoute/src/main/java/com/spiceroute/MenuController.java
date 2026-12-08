
package com.spiceroute;

import java.util.List;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class MenuController {

    private final MenuItemRepository menuItemRepository;

    public MenuController(MenuItemRepository menuItemRepository) {
        this.menuItemRepository = menuItemRepository;
    }

    // Manage Menu Page
    @GetMapping("/admin/menu")
    public String manageMenu(HttpSession session, Model model) {

        if (session.getAttribute("adminLoggedIn") == null) {
            return "redirect:/admin-login";
        }

        List<MenuItem> menuItems = menuItemRepository.findAll();

        model.addAttribute("menuItems", menuItems);
        model.addAttribute("menuItem", new MenuItem());

        return "menu-management";
    }

    // Add Menu Item
    @PostMapping("/admin/menu/add")
    public String addMenuItem(
            @ModelAttribute MenuItem menuItem,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        if (session.getAttribute("adminLoggedIn") == null) {
            return "redirect:/admin-login";
        }

        menuItemRepository.save(menuItem);

        redirectAttributes.addFlashAttribute(
                "successMessage", "Food item added successfully!");

        return "redirect:/admin/menu";
    }

    // Edit Menu Item
    @PostMapping("/admin/menu/edit/{id}")
    public String editMenuItem(
            @PathVariable Long id,
            @ModelAttribute MenuItem updatedItem,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        if (session.getAttribute("adminLoggedIn") == null) {
            return "redirect:/admin-login";
        }

        MenuItem existingItem = menuItemRepository.findById(id).orElse(null);

        if (existingItem != null) {
            existingItem.setName(updatedItem.getName());
            existingItem.setDescription(updatedItem.getDescription());
            existingItem.setPrice(updatedItem.getPrice());
            existingItem.setCategory(updatedItem.getCategory());
            existingItem.setImageUrl(updatedItem.getImageUrl());
            existingItem.setAvailable(updatedItem.isAvailable());

            menuItemRepository.save(existingItem);

            redirectAttributes.addFlashAttribute(
                    "successMessage", "Food item updated successfully!");
        }

        return "redirect:/admin/menu";
    }

    // Delete Menu Item
    @PostMapping("/admin/menu/delete/{id}")
    public String deleteMenuItem(
            @PathVariable Long id,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        if (session.getAttribute("adminLoggedIn") == null) {
            return "redirect:/admin-login";
        }

        menuItemRepository.deleteById(id);

        redirectAttributes.addFlashAttribute(
                "successMessage", "Food item deleted successfully!");

        return "redirect:/admin/menu";
    }
}
