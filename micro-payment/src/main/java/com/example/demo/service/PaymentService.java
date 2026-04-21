package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.example.demo.dto.OrderDto;
import com.example.demo.dto.PaymentResponseDto;
import com.example.demo.dto.UserDto;
import com.example.demo.model.Payment;
import com.example.demo.repository.Paymentrepo;

@Service
public class PaymentService {

    @Autowired
    private Paymentrepo paymentRepo;

    @Autowired
    private WebClient webClient;

    // 🔗 FULL DATA (Payment + Order + User)
    public PaymentResponseDto getFullDetails(int id) {

        Payment payment = paymentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        // 🔥 Order Service call
        OrderDto order = webClient.get()
                .uri("http://localhost:8082/orders/" + payment.getOrder_id())
                .retrieve()
                .bodyToMono(OrderDto.class)
                .block();

        // 🔥 User Service call
        UserDto user = webClient.get()
                .uri("http://localhost:8081/users/" + payment.getUser_id())
                .retrieve()
                .bodyToMono(UserDto.class)
                .block();

        PaymentResponseDto dto = new PaymentResponseDto();

        dto.setPayment_id(payment.getPayment_id());
        dto.setOrder_id(payment.getOrder_id());
        dto.setUser_id(payment.getUser_id());
        dto.setAmount(payment.getAmount());
        dto.setPayment_method(payment.getPayment_method());
        dto.setPayment_status(payment.isPayment_status());
        dto.setTransaction_id(payment.getTransaction_id());
        dto.setPayment_date(payment.getPayment_date());

        dto.setOrder(order);
        dto.setUser(user);

        return dto;
    }

    // CRUD (simple)

    public Payment insert(Payment payment) {
        return paymentRepo.save(payment);
    }

    public Payment update(Payment payment) {
        return paymentRepo.save(payment);
    }

    public void delete(int id) {
        paymentRepo.deleteById(id);
    }

    public Payment fetch(int id) {
        return paymentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }

    public List<Payment> fetchAll() {
        List<Payment> list = new ArrayList<>();
        paymentRepo.findAll().forEach(list::add);
        return list;
    }
}