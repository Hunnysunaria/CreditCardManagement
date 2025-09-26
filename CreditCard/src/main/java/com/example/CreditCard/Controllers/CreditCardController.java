package com.example.CreditCard.Controllers;



import com.example.CreditCard.Model.CreditCard;
import com.example.CreditCard.Service.CreditCardService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/cards")
@RequiredArgsConstructor
public class CreditCardController {
    private final CreditCardService service;

    @PostMapping
    public CreditCard addCard(@RequestBody CreditCard card) {
        return service.addCard(card);
    }

    @GetMapping("/{id}")
    public CreditCard getCard(@PathVariable Long id) {
        return service.getCard(id);
    }

    @GetMapping
    public Page<CreditCard> listCards(Pageable pageable) {
        return service.listCards(pageable);
    }

    @DeleteMapping("/{id}")
    public void deleteCard(@PathVariable Long id) {
        service.deleteCard(id);
    }

    @GetMapping("/{id}/limit")
    public Double[] getLimit(@PathVariable Long id) {
        return service.getLimitInfo(id);
    }
}

