package com.example.lab3.controller;

import com.example.lab3.entity.MenuItem;
import com.example.lab3.service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping({"/menu", "/"})
public class MenuController {

    // Ін’єкція через поле
    @Autowired
    private MenuService menuService;

    /* Ін’єкція через сетер
    private MenuService menuService;

    @Autowired
    public void setMenuService(MenuService menuService) {
        this.menuService = menuService;
    }
    */

    @GetMapping
    public String viewMenu(Model model) {
        model.addAttribute("items", menuService.getAllItems());
        return "menu";
    }

    @PostMapping("/add")
    public String addItem(@RequestParam String name, @RequestParam double price) {
        menuService.addItem(new MenuItem(null, name, price));
        return "redirect:/menu";
    }
}

