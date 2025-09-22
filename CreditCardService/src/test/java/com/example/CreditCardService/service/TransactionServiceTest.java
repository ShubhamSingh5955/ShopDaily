package com.example.CreditCardService.service;

import com.example.CreditCardService.dto.TransactionRequest;
import com.example.CreditCardService.exception.LimitExceededException;
import com.example.CreditCardService.exception.ResourceNotFoundException;
import com.example.CreditCardService.model.CreditCard;
import com.example.CreditCardService.model.Transaction;
import com.example.CreditCardService.repository.CreditCardRepository;
import com.example.CreditCardService.repository.TransactionRepository;
import com.example.CreditCardService.service.impl.TransactionServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.data.domain.*;

import java.util.Optional;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TransactionServiceTest {

    @Mock
    private CreditCardRepository cardRepository;

    @Mock
    private TransactionRepository transactionRepository;

    @InjectMocks
    private TransactionServiceImpl transactionService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testMakeTransaction_Success() {
        CreditCard card = new CreditCard();
        card.setId(1L);
        card.setTotalLimit(10000);
        card.setUsedLimit(2000);

        TransactionRequest request = new TransactionRequest();
        request.setCardId(1L);
        request.setAmount(5000);
        request.setMerchantName("Amazon");

        when(cardRepository.findById(1L)).thenReturn(Optional.of(card));
        when(cardRepository.save(any(CreditCard.class))).thenReturn(card);
        when(transactionRepository.save(any(Transaction.class))).thenAnswer(i -> i.getArguments()[0]);

        var response = transactionService.makeTransaction(request);

        assertNotNull(response);
        assertEquals(5000, response.getAmount());
        assertEquals("Amazon", response.getMerchantName());
    }

    @Test
    void testMakeTransaction_InsufficientLimit() {
        CreditCard card = new CreditCard();
        card.setId(1L);
        card.setTotalLimit(5000);
        card.setUsedLimit(4000);

        TransactionRequest request = new TransactionRequest();
        request.setCardId(1L);
        request.setAmount(2000);
        request.setMerchantName("Amazon");

        when(cardRepository.findById(1L)).thenReturn(Optional.of(card));

        assertThrows(LimitExceededException.class, () -> transactionService.makeTransaction(request));
    }

    @Test
    void testListTransactionsByCard_CardNotFound() {
        when(cardRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> transactionService.listTransactionsByCard(1L, PageRequest.of(0, 5)));
    }
}

