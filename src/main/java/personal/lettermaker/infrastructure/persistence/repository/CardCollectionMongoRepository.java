package personal.lettermaker.infrastructure.persistence.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import personal.lettermaker.infrastructure.persistence.document.CardCollectionDocument;

import java.util.List;

public interface CardCollectionMongoRepository extends MongoRepository<CardCollectionDocument, String> {

    List<CardCollectionDocument> findByOwnerUserId(String ownerUserId);

    @Query("{ 'recipientUserIds': ?0 }")
    List<CardCollectionDocument> findByRecipientUserId(String recipientUserId);
}
