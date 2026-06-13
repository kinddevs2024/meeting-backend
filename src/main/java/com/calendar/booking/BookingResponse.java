package com.calendar.booking;

import java.time.OffsetDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

public record BookingResponse(UUID id, String firstName, String lastName, String email, String authProvider,
                              List<String> codes, OffsetDateTime startAt, String ipAddress, String meetLink,
                              String status, OffsetDateTime createdAt) {
    static BookingResponse from(Booking booking, boolean includeIp) {
        return new BookingResponse(booking.getId(), booking.getFirstName(), booking.getLastName(), booking.getEmail(),
            booking.getAuthProvider(), Arrays.asList(booking.getCodes()), booking.getStartAt(),
            includeIp ? booking.getIpAddress() : null, booking.getMeetLink(), booking.getStatus(), booking.getCreatedAt());
    }
}
