package personal.lettermaker.infrastructure.persistence.adapter;

import org.springframework.stereotype.Component;
import personal.lettermaker.domain.model.Card;
import personal.lettermaker.domain.port.out.CardRepository;
import personal.lettermaker.infrastructure.persistence.mapper.CardMapper;
import personal.lettermaker.infrastructure.persistence.repository.CardMongoRepository;

import java.util.List;
import java.util.Optional;

@Component
public class CardRepositoryAdapter implements CardRepository {

    private final CardMongoRepository mongoRepository;

    public CardRepositoryAdapter(CardMongoRepository mongoRepository) {
        this.mongoRepository = mongoRepository;
    }

    @Override
    public Card save(Card card) {
        return CardMapper.toDomain(mongoRepository.save(CardMapper.toDocument(card)));
    }

    @Override
    public Optional<Card> findById(String id) {
        return mongoRepository.findById(id).map(CardMapper::toDomain);
    }

    @Override
    public List<Card> findByCollectionId(String collectionId) {
        return mongoRepository.findByCollectionId(collectionId).stream()
                .map(CardMapper::toDomain)
                .toList();
    }
}
