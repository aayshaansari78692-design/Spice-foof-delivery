
package com.spiceroute;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final MenuItemRepository menuItemRepository;

    public HomeController(MenuItemRepository menuItemRepository) {
        this.menuItemRepository = menuItemRepository;
    }

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute(
            "menuItems",
            menuItemRepository.findByAvailableTrue()
        );

        return "index";
    }
}
