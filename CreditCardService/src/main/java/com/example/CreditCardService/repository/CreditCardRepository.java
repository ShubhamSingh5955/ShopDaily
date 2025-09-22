package com.example.CreditCardService.repository;

import com.example.CreditCardService.model.CreditCard;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CreditCardRepository extends JpaRepository<CreditCard, Long> {

    // Optional: find by card number if needed
    Optional<CreditCard> findByCardNumber(String cardNumber);
}

