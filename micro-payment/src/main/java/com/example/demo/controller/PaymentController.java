package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.PaymentResponseDto;
import com.example.demo.model.Payment;
import com.example.demo.service.PaymentService;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    // 🔗 FULL RESPONSE
    @GetMapping("/full/{id}")
    public PaymentResponseDto getFull(@PathVariable int id) {
        return paymentService.getFullDetails(id);
    }

    @PostMapping
    public Payment insert(@RequestBody Payment payment) {
        return paymentService.insert(payment);
    }

    @PutMapping
    public Payment update(@RequestBody Payment payment) {
        return paymentService.update(payment);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        paymentService.delete(id);
        return "Deleted";
    }

    @GetMapping("/{id}")
    public Payment fetch(@PathVariable int id) {
        return paymentService.fetch(id);
    }

    @GetMapping
    public List<Payment> fetchAll() {
        return paymentService.fetchAll();
    }
}