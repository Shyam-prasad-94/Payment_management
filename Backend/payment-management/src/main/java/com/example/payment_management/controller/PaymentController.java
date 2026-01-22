package com.example.payment_management.controller;


import org.springframework.web.bind.annotation.*;

import com.example.payment_management.Service.PaymentService;
import com.example.payment_management.dto.PaymentRequestDTO;
import com.example.payment_management.entity.Payment;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "http://localhost:3000")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping("/process")
    public Payment processPayment(@RequestBody PaymentRequestDTO request) {
        return service.processPayment(request);
    }

    @GetMapping
    public List<Payment> getPayments() {
        return service.getAllPayments();
    }

    @PutMapping("/refund/{id}")
    public Payment refund(@PathVariable int id) {
        return service.refundPayment(id);
    }
}

