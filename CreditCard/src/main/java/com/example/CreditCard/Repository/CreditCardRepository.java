package com.example.CreditCard.Repository;




import com.example.CreditCard.Model.CreditCard;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CreditCardRepository extends JpaRepository<CreditCard, Long> {
}

