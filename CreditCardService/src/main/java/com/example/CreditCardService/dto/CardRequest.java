package com.example.CreditCardService.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CardRequest {

    @NotBlank(message = "Card holder name is required")
    private String cardHolderName;

    @Pattern(regexp = "\\d{16}", message = "Card number must be 16 digits")
    private String cardNumber;

    @Pattern(regexp = "(0[1-9]|1[0-2])/\\d{2}", message = "Expiry date must be in MM/yy format")
    private String expiryDate;

    @Pattern(regexp = "\\d{3}", message = "CVV must be 3 digits")
    private String cvv;

    @Min(value = 1, message = "Total limit must be positive")
    private double totalLimit;
}
