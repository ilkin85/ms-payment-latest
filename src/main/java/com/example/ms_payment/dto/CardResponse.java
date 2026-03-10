package com.example.ms_payment.dto;

import java.math.BigDecimal;

public record CardResponse(

        Long id,
        String cardNumber,
        String holderName,
        String expiryDate,
        BigDecimal balance,
        String status

) {}