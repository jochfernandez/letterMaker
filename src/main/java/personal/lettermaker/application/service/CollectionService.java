package personal.lettermaker.application.service;

import org.springframework.stereotype.Service;
import personal.lettermaker.application.dto.CreateCollectionRequest;
import personal.lettermaker.domain.exception.BusinessRuleException;
import personal.lettermaker.domain.exception.ResourceNotFoundException;
import personal.lettermaker.domain.model.CardCollection;
import personal.lettermaker.domain.port.out.CardCollectionRepository;
import personal.lettermaker.domain.port.out.UserRepository;

import java.util.List;
import java.util.Set;

@Service
public class CollectionService {

    private final CardCollectionRepository collectionRepository;
    private final UserRepository userRepository;

    public CollectionService(CardCollectionRepository collectionRepository, UserRepository userRepository) {
        this.collectionRepository = collectionRepository;
        this.userRepository = userRepository;
    }

    public CardCollection create(CreateCollectionRequest request) {
        userRepository.findById(request.ownerUserId())
                .orElseThrow(() -> new ResourceNotFoundException("Owner user not found: " + request.ownerUserId()));

        validateRecipientsExist(request.recipientUserIds());

        CardCollection collection = CardCollection.create(
                request.ownerUserId(), request.name(), request.description(), request.recipientUserIds());
        return collectionRepository.save(collection);
    }

    private void validateRecipientsExist(Set<String> recipientUserIds) {
        for (String recipientId : recipientUserIds) {
            userRepository.findById(recipientId)
                    .orElseThrow(() -> new ResourceNotFoundException("Recipient user not found: " + recipientId));
        }
    }

    public CardCollection getById(String id) {
        return collectionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Collection not found: " + id));
    }

    public List<CardCollection> listByOwner(String ownerUserId) {
        return collectionRepository.findByOwnerUserId(ownerUserId);
    }

    public List<CardCollection> listForRecipient(String recipientUserId) {
        return collectionRepository.findByRecipientUserId(recipientUserId);
    }

    public void requireRecipientAccess(String collectionId, String userId) {
        CardCollection collection = getById(collectionId);
        boolean isOwner = collection.getOwnerUserId().equals(userId);
        if (!isOwner && !collection.isRecipient(userId)) {
            throw new BusinessRuleException("User " + userId + " is not a recipient of collection " + collectionId);
        }
    }
}
