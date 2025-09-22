package com.example.CreditCardService.service;

import com.example.CreditCardService.dto.CardRequest;
import com.example.CreditCardService.exception.ResourceNotFoundException;
import com.example.CreditCardService.model.CreditCard;
import com.example.CreditCardService.repository.CreditCardRepository;
import com.example.CreditCardService.service.impl.CreditCardServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.data.domain.*;

import java.util.Optional;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CreditCardServiceTest {

    @Mock
    private CreditCardRepository cardRepository;

    @InjectMocks
    private CreditCardServiceImpl creditCardService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAddCard() {
        CardRequest request = new CardRequest();
        request.setCardHolderName("John Doe");
        request.setCardNumber("1234567812345678");
        request.setExpiryDate("12/30");
        request.setCvv("123");
        request.setTotalLimit(10000);

        CreditCard savedCard = new CreditCard();
        savedCard.setId(1L);
        savedCard.setCardHolderName("John Doe");
        savedCard.setCardNumber("1234567812345678");
        savedCard.setExpiryDate("12/30");
        savedCard.setCvv("123");
        savedCard.setTotalLimit(10000);
        savedCard.setUsedLimit(0);

        when(cardRepository.save(any(CreditCard.class))).thenReturn(savedCard);

        var response = creditCardService.addCard(request);

        assertNotNull(response);
        assertEquals("John Doe", response.getCardHolderName());
        assertEquals(10000, response.getTotalLimit());
    }

    @Test
    void testGetCardById_NotFound() {
        when(cardRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> creditCardService.getCardById(1L));
    }

    @Test
    void testListCards() {
        CreditCard card = new CreditCard();
        card.setId(1L);
        card.setCardHolderName("John");

        Page<CreditCard> page = new PageImpl<>(List.of(card));
        when(cardRepository.findAll(any(Pageable.class))).thenReturn(page);

        var result = creditCardService.listCards(PageRequest.of(0, 10));
        assertEquals(1, result.getTotalElements());
        assertEquals("John", result.getContent().get(0).getCardHolderName());
    }
}
