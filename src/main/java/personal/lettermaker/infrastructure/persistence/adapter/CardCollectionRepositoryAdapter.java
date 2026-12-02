package personal.lettermaker.infrastructure.persistence.adapter;

import org.springframework.stereotype.Component;
import personal.lettermaker.domain.model.CardCollection;
import personal.lettermaker.domain.port.out.CardCollectionRepository;
import personal.lettermaker.infrastructure.persistence.mapper.CardCollectionMapper;
import personal.lettermaker.infrastructure.persistence.repository.CardCollectionMongoRepository;

import java.util.List;
import java.util.Optional;

@Component
public class CardCollectionRepositoryAdapter implements CardCollectionRepository {

    private final CardCollectionMongoRepository mongoRepository;

    public CardCollectionRepositoryAdapter(CardCollectionMongoRepository mongoRepository) {
        this.mongoRepository = mongoRepository;
    }

    @Override
    public CardCollection save(CardCollection collection) {
        return CardCollectionMapper.toDomain(mongoRepository.save(CardCollectionMapper.toDocument(collection)));
    }

    @Override
    public Optional<CardCollection> findById(String id) {
        return mongoRepository.findById(id).map(CardCollectionMapper::toDomain);
    }

    @Override
    public List<CardCollection> findByOwnerUserId(String ownerUserId) {
        return mongoRepository.findByOwnerUserId(ownerUserId).stream()
                .map(CardCollectionMapper::toDomain)
                .toList();
    }

    @Override
    public List<CardCollection> findByRecipientUserId(String recipientUserId) {
        return mongoRepository.findByRecipientUserId(recipientUserId).stream()
                .map(CardCollectionMapper::toDomain)
                .toList();
    }
}
