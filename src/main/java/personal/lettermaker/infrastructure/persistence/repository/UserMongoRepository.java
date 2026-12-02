package personal.lettermaker.infrastructure.persistence.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import personal.lettermaker.infrastructure.persistence.document.UserDocument;

import java.util.Optional;

public interface UserMongoRepository extends MongoRepository<UserDocument, String> {

    Optional<UserDocument> findByEmail(String email);
}
