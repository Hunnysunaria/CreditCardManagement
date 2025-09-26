package com.example.CreditCard.Service;



import com.example.CreditCard.Exceptions.ResourceNotFoundException;
import com.example.CreditCard.Model.CreditCard;
import com.example.CreditCard.Repository.CreditCardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreditCardServiceImpl implements CreditCardService {
    private final CreditCardRepository repository;

    @Override
    public CreditCard addCard(CreditCard card) {
        return repository.save(card);
    }

    @Override
    public CreditCard getCard(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Card not found with id " + id));
    }

    @Override
    public Page<CreditCard> listCards(Pageable pageable) {
        return repository.findAll(pageable);
    }

    @Override
    public void deleteCard(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Card not found with id " + id);
        }
        repository.deleteById(id);
    }

    @Override
    public Double[] getLimitInfo(Long id) {
        CreditCard card = getCard(id);
        Double available = card.getTotalLimit() - card.getUsedLimit();
        return new Double[]{card.getTotalLimit(), card.getUsedLimit(), available};
    }
}

