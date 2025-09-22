package com.example.CreditCardService.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LimitInfoResponse {
    private double totalLimit;
    private double usedLimit;
    private double availableLimit;
}
