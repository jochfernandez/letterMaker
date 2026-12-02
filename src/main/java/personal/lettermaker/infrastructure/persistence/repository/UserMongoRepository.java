package personal.lettermaker.infrastructure.persistence.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import personal.lettermaker.infrastructure.persistence.document.UserDocument;

import java.util.List;
import java.util.Optional;

public interface UserMongoRepository extends MongoRepository<UserDocument, String> {

    Optional<UserDocument> findByEmail(String email);

    @Query("{ 'displayName': { $regex: ?0, $options: 'i' } }")
    List<UserDocument> searchByDisplayNameContainingIgnoreCase(String displayName);
}
