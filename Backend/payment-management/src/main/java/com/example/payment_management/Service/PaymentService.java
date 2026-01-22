package com.example.payment_management.Service;


import java.util.List;

import com.example.payment_management.dto.PaymentRequestDTO;
import com.example.payment_management.entity.Payment;


public interface PaymentService {

    Payment processPayment(PaymentRequestDTO request);

    List<Payment> getAllPayments();

    Payment refundPayment(int paymentId);
}

