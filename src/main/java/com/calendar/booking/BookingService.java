package com.calendar.booking;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

@Service
public class BookingService {
    private final BookingRepository repository;
    private final MeetService meetService;
    public BookingService(BookingRepository repository, MeetService meetService) { this.repository = repository; this.meetService = meetService; }

    public BookingResponse create(BookingRequest request, String ipAddress, String deviceId) {
        String email = request.email().trim().toLowerCase(Locale.ROOT);
        String first = normalize(request.firstName()); String last = normalize(request.lastName());
        if (repository.existsByNormalizedEmail(email)) throw new DuplicateBookingException("This email already has a booking.");
        if (repository.existsByNormalizedFirstNameAndNormalizedLastName(first, last)) throw new DuplicateBookingException("This full name already has a booking.");
        if (repository.existsByDeviceId(deviceId)) throw new DuplicateBookingException("A meeting has already been booked from this device.");
        if (repository.existsByIpAddress(ipAddress)) throw new DuplicateBookingException("A meeting has already been booked from this IP address.");
        if (repository.existsByStartAt(request.startAt().toInstant())) throw new DuplicateBookingException("This time slot has already been booked.");
        MeetEvent event = meetService.createMeeting(request);
        try {
            Booking booking = new Booking(UUID.randomUUID(), request.firstName(), request.lastName(), request.email(), request.authProvider(),
                request.codes().toArray(String[]::new), request.startAt(), ipAddress, deviceId, event.meetLink(), event.eventId());
            return BookingResponse.from(repository.save(booking), false);
        } catch (DuplicateKeyException exception) {
            throw new DuplicateBookingException("A duplicate booking was detected. Refresh the available slots and try again.");
        }
    }
    public List<String> slots() { return repository.findAllByOrderByStartAtAsc().stream().map(b -> b.getStartAt().toLocalDateTime().toString().substring(0, 16)).toList(); }
    public List<BookingResponse> all() { return repository.findAllByOrderByStartAtAsc().stream().map(b -> BookingResponse.from(b, true)).toList(); }
    public void delete(UUID id) {
        if (!repository.existsById(id)) throw new IllegalArgumentException("Booking was not found.");
        repository.deleteById(id);
    }
    private String normalize(String value) { return value.trim().toLowerCase(Locale.ROOT).replaceAll("\\s+", " "); }
}
