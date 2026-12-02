package personal.lettermaker.application.service;

import org.springframework.stereotype.Service;
import personal.lettermaker.application.dto.CreateCardRequest;
import personal.lettermaker.domain.exception.BusinessRuleException;
import personal.lettermaker.domain.exception.ResourceNotFoundException;
import personal.lettermaker.domain.model.Appointment;
import personal.lettermaker.domain.model.AppointmentStatus;
import personal.lettermaker.domain.model.Card;
import personal.lettermaker.domain.model.CardCollection;
import personal.lettermaker.domain.port.out.CardRepository;
import personal.lettermaker.domain.port.out.CardCollectionRepository;

import java.util.List;

@Service
public class CardService {

    private final CardRepository cardRepository;
    private final CardCollectionRepository collectionRepository;

    public CardService(CardRepository cardRepository, CardCollectionRepository collectionRepository) {
        this.cardRepository = cardRepository;
        this.collectionRepository = collectionRepository;
    }

    public Card addCard(String collectionId, CreateCardRequest request) {
        collectionRepository.findById(collectionId)
                .orElseThrow(() -> new ResourceNotFoundException("Collection not found: " + collectionId));

        Appointment appointment = null;
        if (request.appointment() != null) {
            appointment = Appointment.propose(request.appointment().proposedDateTime(), request.appointment().location());
        }

        Card card = Card.create(collectionId, request.type(), request.title(), request.content(), appointment);
        return cardRepository.save(card);
    }

    public Card getById(String id) {
        return cardRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Card not found: " + id));
    }

    public List<Card> listByCollection(String collectionId) {
        return cardRepository.findByCollectionId(collectionId);
    }

    public Card respondToAppointment(String cardId, String userId, AppointmentStatus status) {
        if (status != AppointmentStatus.ACCEPTED && status != AppointmentStatus.REJECTED) {
            throw new BusinessRuleException("Response status must be ACCEPTED or REJECTED, got: " + status);
        }

        Card card = getById(cardId);
        if (card.getAppointment() == null) {
            throw new BusinessRuleException("Card " + cardId + " has no appointment to respond to");
        }

        CardCollection collection = collectionRepository.findById(card.getCollectionId())
                .orElseThrow(() -> new ResourceNotFoundException("Collection not found: " + card.getCollectionId()));

        if (!collection.isRecipient(userId)) {
            throw new BusinessRuleException("Only a collection recipient can respond to the appointment");
        }

        if (status == AppointmentStatus.ACCEPTED) {
            card.getAppointment().accept(userId);
        } else {
            card.getAppointment().reject(userId);
        }
        return cardRepository.save(card);
    }
}
