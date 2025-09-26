package com.example.CreditCard.Service;



import com.example.CreditCard.Exceptions.LimitExceededException;
import com.example.CreditCard.Exceptions.ResourceNotFoundException;
import com.example.CreditCard.Model.CreditCard;
import com.example.CreditCard.Model.Transaction;
import com.example.CreditCard.Repository.CreditCardRepository;
import com.example.CreditCard.Repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {
    private final TransactionRepository transactionRepo;
    private final CreditCardRepository cardRepo;

    @Override
    public Transaction makeTransaction(Long cardId, Double amount, String merchantName) {
        CreditCard card = cardRepo.findById(cardId)
                .orElseThrow(() -> new ResourceNotFoundException("Card not found"));

        Double available = card.getTotalLimit() - card.getUsedLimit();
        if (amount > available) {
            throw new LimitExceededException("Transaction amount exceeds available limit.");
        }

        card.setUsedLimit(card.getUsedLimit() + amount);
        cardRepo.save(card);

        Transaction tx = new Transaction();
        tx.setCreditCard(card);
        tx.setAmount(amount);
        tx.setMerchantName(merchantName);
        return transactionRepo.save(tx);
    }

    @Override
    public Page<Transaction> getTransactionsByCard(Long cardId, Pageable pageable) {
        CreditCard card = cardRepo.findById(cardId)
                .orElseThrow(() -> new ResourceNotFoundException("Card not found"));
        return transactionRepo.findAll(pageable).map(tx -> tx);
    }
}

