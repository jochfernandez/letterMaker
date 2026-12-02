package personal.lettermaker.domain.model;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class Card {

    private final String id;
    private final String collectionId;
    private final CardType type;
    private final String title;
    private final String content;
    private final Appointment appointment;
    private final Instant createdAt;

    private Card(String id, String collectionId, CardType type, String title, String content,
                 Appointment appointment, Instant createdAt) {
        this.id = id;
        this.collectionId = Objects.requireNonNull(collectionId, "collectionId must not be null");
        this.type = Objects.requireNonNull(type, "type must not be null");
        this.title = Objects.requireNonNull(title, "title must not be null");
        this.content = Objects.requireNonNull(content, "content must not be null");
        this.appointment = appointment;
        this.createdAt = createdAt;
    }

    public static Card create(String collectionId, CardType type, String title, String content, Appointment appointment) {
        return new Card(UUID.randomUUID().toString(), collectionId, type, title, content, appointment, Instant.now());
    }

    public static Card restore(String id, String collectionId, CardType type, String title, String content,
                               Appointment appointment, Instant createdAt) {
        return new Card(id, collectionId, type, title, content, appointment, createdAt);
    }

    public String getId() {
        return id;
    }

    public String getCollectionId() {
        return collectionId;
    }

    public CardType getType() {
        return type;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public Appointment getAppointment() {
        return appointment;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
