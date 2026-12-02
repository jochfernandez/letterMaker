package personal.lettermaker.domain.model;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class User {

    private final String id;
    private final String email;
    private final String displayName;
    private final Instant createdAt;

    private User(String id, String email, String displayName, Instant createdAt) {
        this.id = id;
        this.email = email;
        this.displayName = displayName;
        this.createdAt = createdAt;
    }

    public static User create(String email, String displayName) {
        Objects.requireNonNull(email, "email must not be null");
        Objects.requireNonNull(displayName, "displayName must not be null");
        return new User(UUID.randomUUID().toString(), email, displayName, Instant.now());
    }

    public static User restore(String id, String email, String displayName, Instant createdAt) {
        return new User(id, email, displayName, createdAt);
    }

    public String getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getDisplayName() {
        return displayName;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
