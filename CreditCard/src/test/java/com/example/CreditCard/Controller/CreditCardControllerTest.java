package com.example.CreditCard.Controller;

import com.example.CreditCard.Controllers.CreditCardController;
import com.example.CreditCard.Model.CreditCard;
import com.example.CreditCard.Service.CreditCardService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.*;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
//import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CreditCardController.class)
class CreditCardControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CreditCardService service;

    @Autowired
    private ObjectMapper objectMapper;

    private CreditCard card;

    @BeforeEach
    void setup() {
        card = new CreditCard();
        card.setId(1L);
        card.setCardHolderName("John Doe");
        card.setCardNumber("1234567812345678");
        card.setExpiryDate("12/29");
        card.setCvv("123");
        card.setTotalLimit(10000.0);
        card.setUsedLimit(2000.0);
    }

    @Test
    void testAddCard() throws Exception {
        Mockito.when(service.addCard(any(CreditCard.class))).thenReturn(card);

        mockMvc.perform(post("/api/v1/cards")
                        .with(httpBasic("admin", "admin123"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(card)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.cardHolderName", is("TestingPurposeonly")));
    }

    @Test
    void testGetCard() throws Exception {
        Mockito.when(service.getCard(1L)).thenReturn(card);

        mockMvc.perform(get("/api/v1/cards/1")
                        .with(httpBasic("admin", "admin123")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.cardNumber", is("1234567812345678")));
    }

    @Test
    void testListCards() throws Exception {
        Mockito.when(service.listCards(any(PageRequest.class)))
                .thenReturn(new PageImpl<>(Collections.singletonList(card)));

        mockMvc.perform(get("/api/v1/cards?page=0&size=1")
                        .with(httpBasic("admin", "admin123")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].cardHolderName", is("TESTING PURPOSE ONLY")));
    }

    @Test
    void testGetLimitInfo() throws Exception {
        Mockito.when(service.getLimitInfo(1L)).thenReturn(new Double[]{10000.0, 2000.0, 8000.0});

        mockMvc.perform(get("/api/v1/cards/1/limit")
                        .with(httpBasic("admin", "admin123")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0]", is(10000.0)))
                .andExpect(jsonPath("$[1]", is(2000.0)))
                .andExpect(jsonPath("$[2]", is(8000.0)));
    }
}
