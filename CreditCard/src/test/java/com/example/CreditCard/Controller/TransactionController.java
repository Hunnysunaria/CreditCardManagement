package com.example.CreditCard.Controller;



import com.example.CreditCard.Controllers.TransactionController;
import com.example.CreditCard.Model.CreditCard;
import com.example.CreditCard.Model.Transaction;
import com.example.CreditCard.Service.TransactionService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TransactionController.class)
@EnableWebSecurity
class TransactionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TransactionService service;

    @Autowired
    private ObjectMapper objectMapper;

    private CreditCard card;
    private Transaction transaction;

    @BeforeEach
    void setup() {
        card = new CreditCard();
        card.setId(1L);
        card.setCardHolderName("John Doe");
        card.setTotalLimit(5000.0);
        card.setUsedLimit(1000.0);

        transaction = new Transaction();
        transaction.setId(1L);
        transaction.setCreditCard(card);
        transaction.setAmount(200.0);
        transaction.setMerchantName("Amazon");
    }

    @Test
    void testMakeTransaction() throws Exception {
        Mockito.when(service.makeTransaction(eq(1L), eq(200.0), eq("Amazon")))
                .thenReturn(transaction);

        mockMvc.perform(post("/api/v1/transactions")
                        .with(httpBasic("admin", "admin123"))
                        .param("cardId", "1")
                        .param("amount", "200.0")
                        .param("merchantName", "Amazon")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.merchantName", is("Amazon")));
    }

    @Test
    void testGetTransactionsByCard() throws Exception {
        Mockito.when(service.getTransactionsByCard(eq(1L), any(PageRequest.class)))
                .thenReturn(new PageImpl<>(Collections.singletonList(transaction)));

        mockMvc.perform(get("/api/v1/transactions/by-card/1?page=0&size=1")
                        .with(httpBasic("admin", "admin123")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].merchantName", is("Amazon")));
    }
}

