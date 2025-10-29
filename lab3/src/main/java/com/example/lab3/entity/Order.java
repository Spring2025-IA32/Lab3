package com.example.lab3.entity;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private Long id;
    private List<MenuItem> items = new ArrayList<>();
    private boolean processed = false;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<MenuItem> getItems() {
        return items;
    }

    public void setItems(List<MenuItem> items) {
        this.items = items;
    }

    public boolean isProcessed() {
        return processed;
    }

    public void setProcessed(boolean processed) {
        this.processed = processed;
    }
}
