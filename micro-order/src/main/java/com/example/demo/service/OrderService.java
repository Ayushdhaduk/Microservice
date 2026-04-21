package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.example.demo.dto.OrderWithUserDto;
import com.example.demo.dto.UserDto;
import com.example.demo.model.Order;
import com.example.demo.repository.OrderRepo;

@Service
public class OrderService {

    @Autowired
    private OrderRepo orderRepo;

    @Autowired
    private WebClient webClient;

    // 🔗 Order + User
    public OrderWithUserDto getOrderWithUser(int id) {

        Order order = orderRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));

        // 🔥 call User Service
        UserDto user = webClient.get()
                .uri("http://localhost:8081/users/" + order.getUser_id())
                .retrieve()
                .bodyToMono(UserDto.class)
                .block();

        OrderWithUserDto dto = new OrderWithUserDto();

        dto.setOrder_id(order.getOrder_id());
        dto.setUser_id(order.getUser_id());
        dto.setProduct_id(order.getProduct_id());
        dto.setQuantity(order.getQuantity());
        dto.setTotal_amount(order.getTotal_amount());
        dto.setOrder_status(order.getOrder_status());
        dto.setOrder_date(order.getOrder_date());
        dto.setUser(user);

        return dto;
    }

    // Insert
    public Order insert(Order order) {
        return orderRepo.save(order);
    }

    // Update
    public Order update(Order order) {
        return orderRepo.save(order);
    }

    // Delete
    public void delete(int id) {
        orderRepo.deleteById(id);
    }

    // Fetch by ID
    public Order fetch(int id) {
        return orderRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    // Fetch All
    public List<Order> fetchAll() {
       List<Order> list = new ArrayList<>();
       orderRepo.findAll().forEach(list::add);
       return list;
    }
}