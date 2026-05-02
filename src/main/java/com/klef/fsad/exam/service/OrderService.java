package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.klef.fsad.exam.model.Order;
import com.klef.fsad.exam.repository.OrderRepository;

@Service
public class OrderService {

    @Autowired
    private OrderRepository repo;

    // Add Order
    public Order addOrder(Order order) {
        return repo.save(order);
    }

    // Get All Orders
    public List<Order> getAllOrders() {
        return repo.findAll();
    }
}