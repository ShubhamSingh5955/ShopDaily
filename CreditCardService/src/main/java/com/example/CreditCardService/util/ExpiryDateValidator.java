package com.example.CreditCardService.util;

import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class ExpiryDateValidator {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("MM/yy");

    /**
     * Validates that the expiry date is in MM/yy format and in the future.
     * @param expiryDate - string in MM/yy format
     * @return true if valid and future, false otherwise
     */
    public static boolean isValidFutureExpiry(String expiryDate) {
        try {
            YearMonth ym = YearMonth.parse(expiryDate, FORMATTER);
            YearMonth now = YearMonth.now();
            return ym.isAfter(now);
        } catch (DateTimeParseException e) {
            return false;
        }
    }
}

