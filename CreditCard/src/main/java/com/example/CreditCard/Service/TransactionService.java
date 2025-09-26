package com.example.CreditCard.Service;



import com.example.CreditCard.Model.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TransactionService {
    Transaction makeTransaction(Long cardId, Double amount, String merchantName);
    Page<Transaction> getTransactionsByCard(Long cardId, Pageable pageable);
}

