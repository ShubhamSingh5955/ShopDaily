package com.example.CreditCardService.service.impl;

import com.example.CreditCardService.dto.CardRequest;
import com.example.CreditCardService.dto.CardResponse;
import com.example.CreditCardService.dto.LimitInfoResponse;
import com.example.CreditCardService.exception.ResourceNotFoundException;
import com.example.CreditCardService.model.CreditCard;
import com.example.CreditCardService.repository.CreditCardRepository;
import com.example.CreditCardService.service.CreditCardService;
import com.example.CreditCardService.util.ExpiryDateValidator;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CreditCardServiceImpl implements CreditCardService {

    private final CreditCardRepository cardRepository;

    @Override
    public CardResponse addCard(CardRequest request) {
        // Validate expiry date
        if (!ExpiryDateValidator.isValidFutureExpiry(request.getExpiryDate())) {
            throw new IllegalArgumentException("Expiry date must be valid and in the future");
        }

        CreditCard card = new CreditCard();
        card.setCardHolderName(request.getCardHolderName());
        card.setCardNumber(request.getCardNumber());
        card.setExpiryDate(request.getExpiryDate());
        card.setCvv(request.getCvv());
        card.setTotalLimit(request.getTotalLimit());
        card.setUsedLimit(0.0);

        CreditCard saved = cardRepository.save(card);

        return mapToResponse(saved);
    }

    @Override
    public CardResponse getCardById(Long id) {
        CreditCard card = cardRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Card not found with id: " + id));
        return mapToResponse(card);
    }

    @Override
    public Page<CardResponse> listCards(Pageable pageable) {
        return cardRepository.findAll(pageable).map(this::mapToResponse);
    }

    @Override
    public void deleteCard(Long id) {
        CreditCard card = cardRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Card not found with id: " + id));
        cardRepository.delete(card);
    }

    @Override
    public LimitInfoResponse getLimitInfo(Long id) {
        CreditCard card = cardRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Card not found with id: " + id));
        double available = card.getTotalLimit() - card.getUsedLimit();
        return new LimitInfoResponse(card.getTotalLimit(), card.getUsedLimit(), available);
    }

    private CardResponse mapToResponse(CreditCard card) {
        CardResponse response = new CardResponse();
        response.setId(card.getId());
        response.setCardHolderName(card.getCardHolderName());
        response.setCardNumber(card.getCardNumber()); // mask in real apps
        response.setExpiryDate(card.getExpiryDate());
        response.setTotalLimit(card.getTotalLimit());
        response.setUsedLimit(card.getUsedLimit());
        response.setAvailableLimit(card.getTotalLimit() - card.getUsedLimit());
        return response;
    }
}

