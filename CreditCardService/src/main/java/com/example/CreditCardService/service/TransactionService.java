package com.example.CreditCardService.service;

import com.example.CreditCardService.dto.TransactionRequest;
import com.example.CreditCardService.dto.TransactionResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TransactionService {
    TransactionResponse makeTransaction(TransactionRequest request);
    Page<TransactionResponse> listTransactionsByCard(Long cardId, Pageable pageable);
}