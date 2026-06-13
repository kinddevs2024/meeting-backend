package com.calendar.booking;

import jakarta.validation.constraints.*;
import java.time.OffsetDateTime;
import java.util.List;

public record BookingRequest(
    @NotBlank @Size(max = 80) String firstName,
    @NotBlank @Size(max = 80) String lastName,
    @NotBlank @Email @Size(max = 180) String email,
    @NotBlank @Pattern(regexp = "email|google|yandex|telegram") String authProvider,
    @NotNull @Size(min = 5, max = 5) List<@Pattern(regexp = "\\d{4}") String> codes,
    @NotNull @Future OffsetDateTime startAt
) {}
