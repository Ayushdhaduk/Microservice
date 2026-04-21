package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.OrderWithUserDto;
import com.example.demo.model.Order;
import com.example.demo.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    // 🔗 Order + User
    @GetMapping("/with-user/{id}")
    public OrderWithUserDto getOrderWithUser(@PathVariable int id) {
        return orderService.getOrderWithUser(id);
    }

    @PostMapping
    public Order insert(@RequestBody Order order) {
        return orderService.insert(order);
    }

    @PutMapping
    public Order update(@RequestBody Order order) {
        return orderService.update(order);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        orderService.delete(id);
        return "Deleted Successfully";
    }

    @GetMapping("/{id}")
    public Order fetch(@PathVariable int id) {
        return orderService.fetch(id);
    }

    @GetMapping
    public List<Order> fetchAll() {
        return orderService.fetchAll();
    }
}