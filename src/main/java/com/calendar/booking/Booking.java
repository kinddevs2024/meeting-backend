package com.calendar.booking;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.UUID;

@Document("bookings")
public class Booking {
    @Id private UUID id;
    private String firstName;
    private String lastName;
    private String email;
    private String normalizedFirstName;
    private String normalizedLastName;
    @Indexed(name = "unique_booking_name", unique = true) private String normalizedFullName;
    @Indexed(name = "unique_booking_email", unique = true) private String normalizedEmail;
    private String authProvider;
    private String code1;
    private String code2;
    private String code3;
    private String code4;
    private String code5;
    @Indexed(name = "unique_booking_slot", unique = true) private Instant startAt;
    @Indexed(name = "unique_booking_ip", unique = true) private String ipAddress;
    @Indexed(name = "unique_booking_device", unique = true) private String deviceId;
    @Indexed(name = "unique_booking_fingerprint", unique = true, sparse = true) private String deviceFingerprint;
    private String meetLink;
    private String calendarEventId;
    private String status;
    private Instant createdAt;

    protected Booking() {}

    public Booking(UUID id, String firstName, String lastName, String email, String authProvider, String[] codes,
                   OffsetDateTime startAt, String ipAddress, String deviceId, String meetLink, String calendarEventId) {
        this.id = id; this.firstName = firstName.trim(); this.lastName = lastName.trim(); this.email = email.trim();
        this.normalizedFirstName = normalize(firstName); this.normalizedLastName = normalize(lastName);
        this.normalizedFullName = this.normalizedFirstName + " " + this.normalizedLastName;
        this.normalizedEmail = email.trim().toLowerCase(); this.authProvider = authProvider;
        this.code1 = codes[0]; this.code2 = codes[1]; this.code3 = codes[2]; this.code4 = codes[3]; this.code5 = codes[4];
        this.startAt = startAt.toInstant(); this.ipAddress = ipAddress; this.deviceId = deviceId; this.meetLink = meetLink; this.calendarEventId = calendarEventId;
        this.status = "CONFIRMED"; this.createdAt = Instant.now();
    }

    private static String normalize(String value) { return value.trim().toLowerCase().replaceAll("\\s+", " "); }
    public UUID getId() { return id; } public String getFirstName() { return firstName; } public String getLastName() { return lastName; }
    public String getEmail() { return email; } public String getAuthProvider() { return authProvider; }
    public String[] getCodes() { return new String[]{code1, code2, code3, code4, code5}; }
    public OffsetDateTime getStartAt() { return startAt.atOffset(ZoneOffset.ofHours(5)); } public String getIpAddress() { return ipAddress; }
    public String getMeetLink() { return meetLink; } public String getStatus() { return status; } public OffsetDateTime getCreatedAt() { return createdAt.atOffset(ZoneOffset.ofHours(5)); }
}
