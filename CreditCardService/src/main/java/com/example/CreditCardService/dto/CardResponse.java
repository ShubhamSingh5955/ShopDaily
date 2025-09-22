package com.example.CreditCardService.dto;
import lombok.Data;

@Data
public class CardResponse {
    private Long id;
    private String cardHolderName;
    private String cardNumber; // (mask before returning in real apps)
    private String expiryDate;
    private double totalLimit;
    private double usedLimit;
    private double availableLimit;
}
