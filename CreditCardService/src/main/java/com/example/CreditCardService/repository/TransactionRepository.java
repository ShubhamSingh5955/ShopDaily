package com.example.CreditCardService.repository;

import com.example.CreditCardService.model.CreditCard;
import com.example.CreditCardService.model.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    // Find transactions by card with pagination
    Page<Transaction> findByCard(CreditCard card, Pageable pageable);
}

