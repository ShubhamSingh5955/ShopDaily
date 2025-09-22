package com.example.CreditCardService.service.impl;

import com.example.CreditCardService.dto.TransactionRequest;
import com.example.CreditCardService.dto.TransactionResponse;
import com.example.CreditCardService.exception.LimitExceededException;
import com.example.CreditCardService.exception.ResourceNotFoundException;
import com.example.CreditCardService.model.CreditCard;
import com.example.CreditCardService.model.Transaction;
import com.example.CreditCardService.repository.CreditCardRepository;
import com.example.CreditCardService.repository.TransactionRepository;
import com.example.CreditCardService.service.TransactionService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final CreditCardRepository cardRepository;
    private final TransactionRepository transactionRepository;

    @Override
    @Transactional
    public TransactionResponse makeTransaction(TransactionRequest request) {
        CreditCard card = cardRepository.findById(request.getCardId())
                .orElseThrow(() -> new ResourceNotFoundException("Card not found with id: " + request.getCardId()));

        double available = card.getTotalLimit() - card.getUsedLimit();
        if (request.getAmount() > available) {
            throw new LimitExceededException("Transaction amount exceeds available limit.");
        }

        card.setUsedLimit(card.getUsedLimit() + request.getAmount());
        cardRepository.save(card);

        Transaction txn = new Transaction();
        txn.setCard(card);
        txn.setAmount(request.getAmount());
        txn.setMerchantName(request.getMerchantName());
        txn.setCreatedAt(LocalDateTime.now());

        Transaction savedTxn = transactionRepository.save(txn);

        return mapToResponse(savedTxn);
    }

    @Override
    public Page<TransactionResponse> listTransactionsByCard(Long cardId, Pageable pageable) {
        CreditCard card = cardRepository.findById(cardId)
                .orElseThrow(() -> new ResourceNotFoundException("Card not found with id: " + cardId));
        return transactionRepository.findByCard(card, pageable).map(this::mapToResponse);
    }

    private TransactionResponse mapToResponse(Transaction txn) {
        TransactionResponse response = new TransactionResponse();
        response.setId(txn.getId());
        response.setCardId(txn.getCard().getId());
        response.setAmount(txn.getAmount());
        response.setMerchantName(txn.getMerchantName());
        response.setCreatedAt(txn.getCreatedAt());
        return response;
    }
}
