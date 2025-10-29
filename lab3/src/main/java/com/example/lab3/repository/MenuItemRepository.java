package com.example.lab3.repository;

import com.example.lab3.entity.MenuItem;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class MenuItemRepository {
    private Map<Long, MenuItem> menuItems = new HashMap<>();
    private Long nextId = 1L;

    public List<MenuItem> findAll() {
        return new ArrayList<>(menuItems.values());
    }

    public MenuItem save(MenuItem item) {
        if (item.getId() == null) {
            item.setId(nextId++);
        }
        menuItems.put(item.getId(), item);
        return item;
    }

    public void deleteById(Long id) {
        menuItems.remove(id);
    }

    public Optional<MenuItem> findById(Long id) {
        return Optional.ofNullable(menuItems.get(id));
    }
}