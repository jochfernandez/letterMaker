package personal.lettermaker.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import personal.lettermaker.domain.model.AppointmentStatus;

public record RespondAppointmentRequest(
        @NotNull AppointmentStatus status,
        @NotBlank String userId
) {
}
