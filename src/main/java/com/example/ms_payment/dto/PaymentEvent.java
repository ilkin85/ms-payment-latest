package com.example.ms_payment.dto;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentEvent {

    private Long paymentId;
    private Long studentId;
    private Long courseId;
    private String studentName;
    private String email;
    private String status;
}