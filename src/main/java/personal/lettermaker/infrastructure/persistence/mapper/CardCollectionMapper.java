package personal.lettermaker.infrastructure.persistence.mapper;

import personal.lettermaker.domain.model.CardCollection;
import personal.lettermaker.infrastructure.persistence.document.CardCollectionDocument;

public final class CardCollectionMapper {

    private CardCollectionMapper() {
    }

    public static CardCollectionDocument toDocument(CardCollection collection) {
        return new CardCollectionDocument(collection.getId(), collection.getOwnerUserId(), collection.getName(),
                collection.getDescription(), collection.getRecipientUserIds(), collection.getCreatedAt());
    }

    public static CardCollection toDomain(CardCollectionDocument document) {
        return CardCollection.restore(document.getId(), document.getOwnerUserId(), document.getName(),
                document.getDescription(), document.getRecipientUserIds(), document.getCreatedAt());
    }
}
