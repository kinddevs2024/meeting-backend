package com.calendar.booking;

import org.springframework.data.mongodb.repository.MongoRepository;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface BookingRepository extends MongoRepository<Booking, UUID> {
    boolean existsByNormalizedEmail(String email);
    boolean existsByNormalizedFirstNameAndNormalizedLastName(String firstName, String lastName);
    boolean existsByDeviceId(String deviceId);
    boolean existsByIpAddress(String ipAddress);
    boolean existsByStartAt(Instant startAt);
    List<Booking> findAllByOrderByStartAtAsc();
}
