package com.example.ms_payment.client;

import com.example.ms_payment.dto.CardResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;


@FeignClient(name = "ms-card", url = "${card.service.url}")
public interface CardClient {

    @GetMapping("/api/v1/cards/{number}/balance")
    BigDecimal getBalance(@PathVariable String number);

    @PatchMapping("/api/v1/cards/{number}/deduct")
    CardResponse deductBalance(
            @PathVariable String number,
            @RequestParam BigDecimal amount
    );
}