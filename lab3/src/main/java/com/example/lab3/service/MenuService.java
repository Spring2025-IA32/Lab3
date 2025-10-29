package com.example.lab3.service;

import com.example.lab3.entity.MenuItem;
import com.example.lab3.repository.MenuItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // singleton за замовчуванням
public class MenuService {

    private final MenuItemRepository menuItemRepository;

    // Ін’єкція через конструктор
    @Autowired
    public MenuService(MenuItemRepository menuItemRepository) {
        this.menuItemRepository = menuItemRepository;
    }

    public List<MenuItem> getAllItems() {
        return menuItemRepository.findAll();
    }

    public MenuItem addItem(MenuItem item) {
        return menuItemRepository.save(item);
    }

    public void removeItem(Long id) {
        menuItemRepository.deleteById(id);
    }
}
