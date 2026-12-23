package com.infoken.book_rent.controller;

import com.infoken.book_rent.service.FeeService;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FeeController {

    private final FeeService feeService;

    public FeeController(FeeService feeService) {
        this.feeService = feeService;
    }

    @GetMapping("/api/fees")
    public Map<String, BigDecimal> fees(
            @RequestParam @PositiveOrZero BigDecimal rentalFee,
            @RequestParam @PositiveOrZero BigDecimal dailyLateFee,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dueDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate returnDate) {
        return Map.of("total", feeService.total(rentalFee, dailyLateFee, dueDate, returnDate));
    }
}
