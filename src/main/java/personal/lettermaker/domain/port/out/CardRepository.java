package personal.lettermaker.domain.port.out;

import personal.lettermaker.domain.model.Card;

import java.util.List;
import java.util.Optional;

public interface CardRepository {

    Card save(Card card);

    Optional<Card> findById(String id);

    List<Card> findByCollectionId(String collectionId);
}
