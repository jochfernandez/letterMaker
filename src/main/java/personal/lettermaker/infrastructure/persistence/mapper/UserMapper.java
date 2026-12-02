package personal.lettermaker.infrastructure.persistence.mapper;

import personal.lettermaker.domain.model.User;
import personal.lettermaker.infrastructure.persistence.document.UserDocument;

public final class UserMapper {

    private UserMapper() {
    }

    public static UserDocument toDocument(User user) {
        return new UserDocument(user.getId(), user.getEmail(), user.getDisplayName(), user.getCreatedAt());
    }

    public static User toDomain(UserDocument document) {
        return User.restore(document.getId(), document.getEmail(), document.getDisplayName(), document.getCreatedAt());
    }
}
