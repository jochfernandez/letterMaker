package personal.lettermaker.infrastructure.web.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import personal.lettermaker.application.dto.CreateUserRequest;
import personal.lettermaker.application.dto.UserResponse;
import personal.lettermaker.application.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse create(@Valid @RequestBody CreateUserRequest request) {
        return UserResponse.from(userService.register(request));
    }

    @GetMapping("/{id}")
    public UserResponse getById(@PathVariable String id) {
        return UserResponse.from(userService.getById(id));
    }

    @GetMapping
    public UserResponse getByEmail(@RequestParam String email) {
        return UserResponse.from(userService.getByEmail(email));
    }

    @GetMapping("/search")
    public List<UserResponse> search(@RequestParam String displayName) {
        return userService.searchByDisplayName(displayName).stream()
                .map(UserResponse::from)
                .toList();
    }
}
