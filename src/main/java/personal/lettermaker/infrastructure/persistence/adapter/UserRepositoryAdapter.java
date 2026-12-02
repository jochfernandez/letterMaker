package personal.lettermaker.infrastructure.persistence.adapter;

import org.springframework.stereotype.Component;
import personal.lettermaker.domain.model.User;
import personal.lettermaker.domain.port.out.UserRepository;
import personal.lettermaker.infrastructure.persistence.mapper.UserMapper;
import personal.lettermaker.infrastructure.persistence.repository.UserMongoRepository;

import java.util.List;
import java.util.Optional;

@Component
public class UserRepositoryAdapter implements UserRepository {

    private final UserMongoRepository mongoRepository;

    public UserRepositoryAdapter(UserMongoRepository mongoRepository) {
        this.mongoRepository = mongoRepository;
    }

    @Override
    public User save(User user) {
        return UserMapper.toDomain(mongoRepository.save(UserMapper.toDocument(user)));
    }

    @Override
    public Optional<User> findById(String id) {
        return mongoRepository.findById(id).map(UserMapper::toDomain);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return mongoRepository.findByEmail(email).map(UserMapper::toDomain);
    }

    @Override
    public List<User> searchByDisplayNameContainingIgnoreCase(String displayName) {
        return mongoRepository.searchByDisplayNameContainingIgnoreCase(displayName).stream()
                .map(UserMapper::toDomain)
                .toList();
    }
}
