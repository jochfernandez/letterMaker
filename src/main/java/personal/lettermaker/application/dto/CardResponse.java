package personal.lettermaker.application.dto;

import personal.lettermaker.domain.model.Appointment;
import personal.lettermaker.domain.model.Card;
import personal.lettermaker.domain.model.CardType;

import java.time.Instant;
import java.time.LocalDateTime;

public record CardResponse(String id, String collectionId, CardType type, String title, String content,
                           AppointmentResponse appointment, Instant createdAt) {

    public record AppointmentResponse(LocalDateTime proposedDateTime, String location,
                                      String status, String respondedByUserId, Instant respondedAt) {

        static AppointmentResponse from(Appointment appointment) {
            if (appointment == null) {
                return null;
            }
            return new AppointmentResponse(appointment.getProposedDateTime(), appointment.getLocation(),
                    appointment.getStatus().name(), appointment.getRespondedByUserId(), appointment.getRespondedAt());
        }
    }

    public static CardResponse from(Card card) {
        return new CardResponse(card.getId(), card.getCollectionId(), card.getType(), card.getTitle(),
                card.getContent(), AppointmentResponse.from(card.getAppointment()), card.getCreatedAt());
    }
}
