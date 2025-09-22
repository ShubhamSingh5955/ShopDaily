package com.example.CreditCardService.controller;

import com.example.CreditCardService.dto.TransactionRequest;
import com.example.CreditCardService.dto.TransactionResponse;
import com.example.CreditCardService.service.TransactionService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    // Make transaction
    @PostMapping
    public ResponseEntity<TransactionResponse> makeTransaction(
            @Valid @RequestBody TransactionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(transactionService.makeTransaction(request));
    }

}
