package com.example.ms_payment.controller;

import com.example.ms_payment.dto.PaymentRequest;
import com.example.ms_payment.dto.PaymentResponse;
import com.example.ms_payment.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService service;

    @PostMapping
    public ResponseEntity<PaymentResponse> makePayment(
            @RequestBody PaymentRequest request) {

        return ResponseEntity.ok(service.makePayment(request));
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<PaymentResponse>> getPaymentsByStudent(
            @PathVariable Long studentId) {

        return ResponseEntity.ok(service.getPaymentsByStudent(studentId));
    }

}