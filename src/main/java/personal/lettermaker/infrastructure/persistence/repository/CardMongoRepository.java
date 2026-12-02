package personal.lettermaker.infrastructure.persistence.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import personal.lettermaker.infrastructure.persistence.document.CardDocument;

import java.util.List;

public interface CardMongoRepository extends MongoRepository<CardDocument, String> {

    List<CardDocument> findByCollectionId(String collectionId);
}
