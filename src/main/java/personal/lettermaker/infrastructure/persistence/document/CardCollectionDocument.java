package personal.lettermaker.infrastructure.persistence.document;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.LinkedHashSet;
import java.util.Set;

@Document(collection = "card_collections")
public class CardCollectionDocument {

    @Id
    private String id;
    private String ownerUserId;
    private String name;
    private String description;
    private Set<String> recipientUserIds = new LinkedHashSet<>();
    private Instant createdAt;

    public CardCollectionDocument() {
    }

    public CardCollectionDocument(String id, String ownerUserId, String name, String description,
                                  Set<String> recipientUserIds, Instant createdAt) {
        this.id = id;
        this.ownerUserId = ownerUserId;
        this.name = name;
        this.description = description;
        this.recipientUserIds = recipientUserIds;
        this.createdAt = createdAt;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getOwnerUserId() {
        return ownerUserId;
    }

    public void setOwnerUserId(String ownerUserId) {
        this.ownerUserId = ownerUserId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Set<String> getRecipientUserIds() {
        return recipientUserIds;
    }

    public void setRecipientUserIds(Set<String> recipientUserIds) {
        this.recipientUserIds = recipientUserIds;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
