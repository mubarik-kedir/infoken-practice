package com.infoken.book_rent;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class FeeApiTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void returnsTotal() throws Exception {
        mvc.perform(get("/api/fees?rentalFee=10&dailyLateFee=2&dueDate=2027-01-01&returnDate=2027-01-04"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.total").value(16));
    }

    @Test
    void rejectsNegativeFee() throws Exception {
        mvc.perform(get("/api/fees?rentalFee=-1&dailyLateFee=2&dueDate=2027-01-01&returnDate=2027-01-04"))
                .andExpect(status().isBadRequest());
    }
}
