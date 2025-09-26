package com.example.CreditCard.Service;



import com.example.CreditCard.Model.CreditCard;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CreditCardService {
    CreditCard addCard(CreditCard card);
    CreditCard getCard(Long id);
    Page<CreditCard> listCards(Pageable pageable);
    void deleteCard(Long id);
    Double[] getLimitInfo(Long id);
}

