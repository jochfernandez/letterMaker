package personal.lettermaker.application.dto;

import personal.lettermaker.domain.model.CardCollection;

import java.time.Instant;
import java.util.Set;

public record CollectionResponse(String id, String ownerUserId, String name, String description,
                                 Set<String> recipientUserIds, Instant createdAt) {

    public static CollectionResponse from(CardCollection collection) {
        return new CollectionResponse(collection.getId(), collection.getOwnerUserId(), collection.getName(),
                collection.getDescription(), collection.getRecipientUserIds(), collection.getCreatedAt());
    }
}
