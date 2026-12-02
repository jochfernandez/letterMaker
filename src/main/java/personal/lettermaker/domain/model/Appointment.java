package personal.lettermaker.domain.model;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Objects;

public class Appointment {

    private final LocalDateTime proposedDateTime;
    private final String location;
    private AppointmentStatus status;
    private String respondedByUserId;
    private Instant respondedAt;

    private Appointment(LocalDateTime proposedDateTime, String location) {
        this.proposedDateTime = Objects.requireNonNull(proposedDateTime, "proposedDateTime must not be null");
        this.location = location;
        this.status = AppointmentStatus.PENDING;
    }

    public static Appointment propose(LocalDateTime proposedDateTime, String location) {
        return new Appointment(proposedDateTime, location);
    }

    public static Appointment restore(LocalDateTime proposedDateTime, String location,
                                      AppointmentStatus status, String respondedByUserId, Instant respondedAt) {
        Appointment appointment = new Appointment(proposedDateTime, location);
        appointment.status = status;
        appointment.respondedByUserId = respondedByUserId;
        appointment.respondedAt = respondedAt;
        return appointment;
    }

    public void accept(String userId) {
        ensurePending();
        this.status = AppointmentStatus.ACCEPTED;
        this.respondedByUserId = userId;
        this.respondedAt = Instant.now();
    }

    public void reject(String userId) {
        ensurePending();
        this.status = AppointmentStatus.REJECTED;
        this.respondedByUserId = userId;
        this.respondedAt = Instant.now();
    }

    private void ensurePending() {
        if (status != AppointmentStatus.PENDING) {
            throw new IllegalStateException("Appointment already responded with status: " + status);
        }
    }

    public LocalDateTime getProposedDateTime() {
        return proposedDateTime;
    }

    public String getLocation() {
        return location;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public String getRespondedByUserId() {
        return respondedByUserId;
    }

    public Instant getRespondedAt() {
        return respondedAt;
    }
}
