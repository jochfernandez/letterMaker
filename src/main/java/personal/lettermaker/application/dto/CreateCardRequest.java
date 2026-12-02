package personal.lettermaker.application.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import personal.lettermaker.domain.model.CardType;

import java.time.LocalDateTime;

public record CreateCardRequest(
        @NotNull CardType type,
        @NotBlank String title,
        @NotBlank String content,
        @Valid AppointmentRequest appointment
) {

    public record AppointmentRequest(
            @NotNull LocalDateTime proposedDateTime,
            String location
    ) {
    }
}
