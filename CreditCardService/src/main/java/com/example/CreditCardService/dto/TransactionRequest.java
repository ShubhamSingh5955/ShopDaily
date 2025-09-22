package com.example.CreditCardService.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class TransactionRequest {

    @NotNull(message = "Card ID is required")
    private Long cardId;

    @Positive(message = "Amount must be greater than zero")
    private double amount;

    @NotBlank(message = "Merchant name is required")
    private String merchantName;
}
