package com.example.CreditCardService.service;

import com.example.CreditCardService.dto.CardRequest;
import com.example.CreditCardService.dto.CardResponse;
import com.example.CreditCardService.dto.LimitInfoResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CreditCardService {
    CardResponse addCard(CardRequest request);
    CardResponse getCardById(Long id);
    Page<CardResponse> listCards(Pageable pageable);
    void deleteCard(Long id);
    LimitInfoResponse getLimitInfo(Long id);
}
