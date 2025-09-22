package com.example.CreditCardService.controller;

import com.example.CreditCardService.dto.CardRequest;
import com.example.CreditCardService.dto.CardResponse;
import com.example.CreditCardService.dto.LimitInfoResponse;
import com.example.CreditCardService.dto.TransactionResponse;
import com.example.CreditCardService.service.CreditCardService;

import com.example.CreditCardService.service.TransactionService;
import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/cards")
public class CreditCardController {

    private final CreditCardService cardService;
    private final TransactionService transactionService;


    public CreditCardController(CreditCardService cardService,TransactionService transactionService) {
        this.cardService = cardService;
        this.transactionService = transactionService;
    }

    // Add new card
    @PostMapping
    public ResponseEntity<CardResponse> addCard(@Valid @RequestBody CardRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(cardService.addCard(request));
    }

    // Get card by ID
    @GetMapping("/{id}")
    public ResponseEntity<CardResponse> getCardById(@PathVariable Long id) {
        return ResponseEntity.ok(cardService.getCardById(id));
    }

    // List all cards with pagination
    @GetMapping
    public ResponseEntity<Page<CardResponse>> listCards(Pageable pageable) {
        return ResponseEntity.ok(cardService.listCards(pageable));
    }

    // Delete card by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCard(@PathVariable Long id) {
        cardService.deleteCard(id);
        return ResponseEntity.noContent().build();
    }

    // Get card limit info
    @GetMapping("/{id}/limit")
    public ResponseEntity<LimitInfoResponse> getLimitInfo(@PathVariable Long id) {
        return ResponseEntity.ok(cardService.getLimitInfo(id));
    }

    // List transactions for a card
    @GetMapping("/{cardId}/transactions")
    public ResponseEntity<Page<TransactionResponse>> listTransactionsByCard(
            @PathVariable Long cardId, Pageable pageable) {
        return ResponseEntity.ok(transactionService.listTransactionsByCard(cardId, pageable));
    }
}
