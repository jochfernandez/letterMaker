package personal.lettermaker.application.service;

import org.springframework.stereotype.Service;
import personal.lettermaker.application.dto.CreateUserRequest;
import personal.lettermaker.domain.exception.BusinessRuleException;
import personal.lettermaker.domain.exception.ResourceNotFoundException;
import personal.lettermaker.domain.model.User;
import personal.lettermaker.domain.port.out.UserRepository;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User register(CreateUserRequest request) {
        userRepository.findByEmail(request.email())
                .ifPresent(existing -> {
                    throw new BusinessRuleException("Email already registered: " + request.email());
                });
        return userRepository.save(User.create(request.email(), request.displayName()));
    }

    public User getById(String id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));
    }

    public User getByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));
    }

    public List<User> searchByDisplayName(String displayName) {
        return userRepository.searchByDisplayNameContainingIgnoreCase(displayName);
    }
}
