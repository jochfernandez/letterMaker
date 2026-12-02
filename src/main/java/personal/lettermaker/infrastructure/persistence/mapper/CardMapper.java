package personal.lettermaker.infrastructure.persistence.mapper;

import personal.lettermaker.domain.model.Appointment;
import personal.lettermaker.domain.model.AppointmentStatus;
import personal.lettermaker.domain.model.Card;
import personal.lettermaker.domain.model.CardType;
import personal.lettermaker.infrastructure.persistence.document.CardDocument;

public final class CardMapper {

    private CardMapper() {
    }

    public static CardDocument toDocument(Card card) {
        CardDocument.AppointmentDocument appointmentDocument = null;
        if (card.getAppointment() != null) {
            Appointment appointment = card.getAppointment();
            appointmentDocument = new CardDocument.AppointmentDocument(
                    appointment.getProposedDateTime(), appointment.getLocation(),
                    appointment.getStatus().name(), appointment.getRespondedByUserId(), appointment.getRespondedAt());
        }
        return new CardDocument(card.getId(), card.getCollectionId(), card.getType().name(), card.getTitle(),
                card.getContent(), appointmentDocument, card.getCreatedAt());
    }

    public static Card toDomain(CardDocument document) {
        Appointment appointment = null;
        if (document.getAppointment() != null) {
            CardDocument.AppointmentDocument a = document.getAppointment();
            appointment = Appointment.restore(a.getProposedDateTime(), a.getLocation(),
                    a.getStatus() == null ? AppointmentStatus.PENDING : AppointmentStatus.valueOf(a.getStatus()),
                    a.getRespondedByUserId(), a.getRespondedAt());
        }
        return Card.restore(document.getId(), document.getCollectionId(), CardType.valueOf(document.getType()),
                document.getTitle(), document.getContent(), appointment, document.getCreatedAt());
    }
}
