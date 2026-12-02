package personal.lettermaker.domain.port.out;

import personal.lettermaker.domain.model.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {

    User save(User user);

    Optional<User> findById(String id);

    Optional<User> findByEmail(String email);

    List<User> searchByDisplayNameContainingIgnoreCase(String displayName);
}
