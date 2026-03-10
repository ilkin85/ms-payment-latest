package com.example.ms_payment.service;

import com.example.ms_payment.client.CardClient;
import com.example.ms_payment.config.PaymentProducer;
import com.example.ms_payment.dto.PaymentEvent;
import com.example.ms_payment.dto.PaymentRequest;
import com.example.ms_payment.dto.PaymentResponse;
import com.example.ms_payment.entity.Payment;
import com.example.ms_payment.entity.PaymentStatus;
import com.example.ms_payment.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository repository;
    private final CardClient cardClient;
    private final PaymentProducer producer;

    @Transactional
    public PaymentResponse makePayment(PaymentRequest request) {

        BigDecimal balance = cardClient.getBalance(request.cardNumber());

        if (balance.compareTo(request.amount()) < 0) {
            throw new RuntimeException("Insufficient balance");
        }

        cardClient.deductBalance(request.cardNumber(), request.amount());

        Payment payment = Payment.builder()
                .studentId(request.studentId())
                .courseId(request.courseId())
                .amount(request.amount())
                .status(PaymentStatus.SUCCESS)
                .build();

        repository.save(payment);

        PaymentEvent event = PaymentEvent.builder()
                .paymentId(payment.getId())
                .studentId(request.studentId())
                .courseId(request.courseId())
                .studentName(request.studentName())
                .email(request.email())
                .status(payment.getStatus().name())
                .build();

        producer.sendPaymentSuccess(event);

        return new PaymentResponse(
                payment.getId(),
                payment.getAmount(),
                payment.getStatus().name(),
                payment.getStudentId(),
                payment.getCourseId(),
                payment.getCreatedAt()
        );
    }

    @Transactional(readOnly = true)
    public List<PaymentResponse> getPaymentsByStudent(Long studentId) {

        return repository.findByStudentId(studentId)
                .stream()
                .map(p -> new PaymentResponse(
                        p.getId(),
                        p.getAmount(),
                        p.getStatus().name(),
                        p.getStudentId(),
                        p.getCourseId(),
                        p.getCreatedAt()
                ))
                .toList();
    }
}