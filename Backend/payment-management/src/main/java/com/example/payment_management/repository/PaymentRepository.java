package com.example.payment_management.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.payment_management.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Integer> {
}

