package personal.lettermaker.domain.model;

import java.time.Instant;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

public class CardCollection {

    private final String id;
    private final String ownerUserId;
    private final String name;
    private final String description;
    private final Set<String> recipientUserIds;
    private final Instant createdAt;

    private CardCollection(String id, String ownerUserId, String name, String description,
                           Set<String> recipientUserIds, Instant createdAt) {
        this.id = id;
        this.ownerUserId = Objects.requireNonNull(ownerUserId, "ownerUserId must not be null");
        this.name = Objects.requireNonNull(name, "name must not be null");
        this.description = description;
        this.recipientUserIds = Collections.unmodifiableSet(new LinkedHashSet<>(recipientUserIds));
        this.createdAt = createdAt;
    }

    public static CardCollection create(String ownerUserId, String name, String description, Set<String> recipientUserIds) {
        Objects.requireNonNull(recipientUserIds, "recipientUserIds must not be null");
        if (recipientUserIds.isEmpty()) {
            throw new IllegalArgumentException("A collection must have at least one recipient");
        }
        return new CardCollection(UUID.randomUUID().toString(), ownerUserId, name, description,
                recipientUserIds, Instant.now());
    }

    public static CardCollection restore(String id, String ownerUserId, String name, String description,
                                         Set<String> recipientUserIds, Instant createdAt) {
        return new CardCollection(id, ownerUserId, name, description, recipientUserIds, createdAt);
    }

    public boolean isRecipient(String userId) {
        return recipientUserIds.contains(userId);
    }

    public String getId() {
        return id;
    }

    public String getOwnerUserId() {
        return ownerUserId;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Set<String> getRecipientUserIds() {
        return recipientUserIds;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
