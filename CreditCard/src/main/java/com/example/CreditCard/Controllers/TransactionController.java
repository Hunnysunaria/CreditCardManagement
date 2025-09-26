package com.example.CreditCard.Controllers;


import com.example.CreditCard.Model.Transaction;
import com.example.CreditCard.Service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {
    private final TransactionService service;

    @PostMapping
    public Transaction makeTransaction(@RequestParam Long cardId,
                                       @RequestParam Double amount,
                                       @RequestParam String merchantName) {
        return service.makeTransaction(cardId, amount, merchantName);
    }

    @GetMapping("/by-card/{cardId}")
    public Page<Transaction> getTransactions(@PathVariable Long cardId, Pageable pageable) {
        return service.getTransactionsByCard(cardId, pageable);
    }
}

