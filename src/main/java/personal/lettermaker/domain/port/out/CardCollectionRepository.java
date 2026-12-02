package personal.lettermaker.domain.port.out;

import personal.lettermaker.domain.model.CardCollection;

import java.util.List;
import java.util.Optional;

public interface CardCollectionRepository {

    CardCollection save(CardCollection collection);

    Optional<CardCollection> findById(String id);

    List<CardCollection> findByOwnerUserId(String ownerUserId);

    List<CardCollection> findByRecipientUserId(String recipientUserId);
}
