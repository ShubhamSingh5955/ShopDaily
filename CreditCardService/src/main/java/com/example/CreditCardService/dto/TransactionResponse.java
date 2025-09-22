package com.example.CreditCardService.dto;


import java.time.LocalDateTime;
import lombok.Data;

@Data
public class TransactionResponse {
    private Long id;
    private Long cardId;
    private double amount;
    private String merchantName;
    private LocalDateTime createdAt;
}