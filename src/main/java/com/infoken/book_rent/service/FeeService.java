package com.infoken.book_rent.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import org.springframework.stereotype.Service;

@Service
public class FeeService {

    /** Total = rental fee + (days late x daily late fee). */
    public BigDecimal total(BigDecimal rentalFee, BigDecimal dailyLateFee,
            LocalDate dueDate, LocalDate returnDate) {
        // An early or on-time return has zero late days
        long daysLate = Math.max(0, ChronoUnit.DAYS.between(dueDate, returnDate));
        return rentalFee.add(dailyLateFee.multiply(BigDecimal.valueOf(daysLate)));
    }
}
