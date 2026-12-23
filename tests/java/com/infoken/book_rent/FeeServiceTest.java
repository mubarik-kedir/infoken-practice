package com.infoken.book_rent;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.infoken.book_rent.service.FeeService;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class FeeServiceTest {

    private final FeeService service = new FeeService();
    private final LocalDate due = LocalDate.of(2027, 1, 1);

    @Test
    void addsLateFeeForEachLateDay() {
        assertEquals(BigDecimal.valueOf(16), service.total(
                BigDecimal.TEN, BigDecimal.valueOf(2), due, due.plusDays(3)));
    }

    @Test
    void earlyReturnHasNoLateFee() {
        assertEquals(BigDecimal.TEN, service.total(
                BigDecimal.TEN, BigDecimal.valueOf(2), due, due.minusDays(2)));
    }
}
