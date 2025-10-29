package com.example.lab3.service;

import com.example.lab3.entity.MenuItem;
import com.example.lab3.entity.Order;
import com.example.lab3.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Scope("prototype") // для демонстрації prototype
public class OrderService {

    private final OrderRepository orderRepository;

    @Autowired
    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order createOrder() {
        return orderRepository.save(new Order());
    }

    public void addItemToOrder(Order order, MenuItem item) {
        order.getItems().add(item);
        orderRepository.save(order);
    }

    public void processOrder(Order order) {
        order.setProcessed(true);
        orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}
