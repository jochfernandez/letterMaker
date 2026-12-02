package personal.lettermaker.infrastructure.persistence.document;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.time.LocalDateTime;

@Document(collection = "cards")
public class CardDocument {

    @Id
    private String id;
    private String collectionId;
    private String type;
    private String title;
    private String content;
    private AppointmentDocument appointment;
    private Instant createdAt;

    public CardDocument() {
    }

    public CardDocument(String id, String collectionId, String type, String title, String content,
                        AppointmentDocument appointment, Instant createdAt) {
        this.id = id;
        this.collectionId = collectionId;
        this.type = type;
        this.title = title;
        this.content = content;
        this.appointment = appointment;
        this.createdAt = createdAt;
    }

    public static class AppointmentDocument {

        private LocalDateTime proposedDateTime;
        private String location;
        private String status;
        private String respondedByUserId;
        private Instant respondedAt;

        public AppointmentDocument() {
        }

        public AppointmentDocument(LocalDateTime proposedDateTime, String location, String status,
                                   String respondedByUserId, Instant respondedAt) {
            this.proposedDateTime = proposedDateTime;
            this.location = location;
            this.status = status;
            this.respondedByUserId = respondedByUserId;
            this.respondedAt = respondedAt;
        }

        public LocalDateTime getProposedDateTime() {
            return proposedDateTime;
        }

        public void setProposedDateTime(LocalDateTime proposedDateTime) {
            this.proposedDateTime = proposedDateTime;
        }

        public String getLocation() {
            return location;
        }

        public void setLocation(String location) {
            this.location = location;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getRespondedByUserId() {
            return respondedByUserId;
        }

        public void setRespondedByUserId(String respondedByUserId) {
            this.respondedByUserId = respondedByUserId;
        }

        public Instant getRespondedAt() {
            return respondedAt;
        }

        public void setRespondedAt(Instant respondedAt) {
            this.respondedAt = respondedAt;
        }
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCollectionId() {
        return collectionId;
    }

    public void setCollectionId(String collectionId) {
        this.collectionId = collectionId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public AppointmentDocument getAppointment() {
        return appointment;
    }

    public void setAppointment(AppointmentDocument appointment) {
        this.appointment = appointment;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
