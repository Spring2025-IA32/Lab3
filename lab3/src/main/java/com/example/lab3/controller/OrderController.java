package com.example.lab3.controller;

import com.example.lab3.entity.MenuItem;
import com.example.lab3.entity.Order;
import com.example.lab3.service.MenuService;
import com.example.lab3.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@RequestMapping("/orders")
@SessionAttributes("order") // order зберігається в сесії
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private MenuService menuService;

    @ModelAttribute("order")
    public Order createOrder() {
        return orderService.createOrder(); // створюється лише один раз на сесію
    }

    @GetMapping("/new")
    public String newOrder(Model model, @ModelAttribute("order") Order order) {
        model.addAttribute("menuItems", menuService.getAllItems());
        return "newOrder";
    }

    @PostMapping("/addItem")
    public String addItem(@RequestParam Long menuItemId, @ModelAttribute("order") Order order) {
        MenuItem item = menuService.getAllItems().stream()
                .filter(m -> m.getId().equals(menuItemId))
                .findFirst()
                .orElseThrow();
        orderService.addItemToOrder(order, item);
        return "redirect:/orders/new";
    }

    @PostMapping("/submit")
    public String submitOrder(@ModelAttribute("order") Order order, SessionStatus status) {
        orderService.processOrder(order);
        status.setComplete(); // очищаємо order зі сесії після відправки
        return "redirect:/orders/new";
    }
}

