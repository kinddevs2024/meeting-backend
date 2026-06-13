package com.calendar.booking;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class BookingController {
    private final BookingService service;
    public BookingController(BookingService service) { this.service = service; }
    @PostMapping("/bookings") @ResponseStatus(HttpStatus.CREATED)
    public BookingResponse create(@Valid @RequestBody BookingRequest request, HttpServletRequest servletRequest,
                                  @RequestHeader(value = "X-Device-ID", required = false) String deviceId) {
        String identity = deviceId == null || deviceId.isBlank() ? clientIp(servletRequest) : deviceId.trim();
        return service.create(request, clientIp(servletRequest), identity);
    }
    @GetMapping("/bookings/slots") public List<String> slots() { return service.slots(); }
    private String clientIp(HttpServletRequest request) {
        String forwarded = request.getHeader("X-Forwarded-For");
        return forwarded == null || forwarded.isBlank() ? request.getRemoteAddr() : forwarded.split(",")[0].trim();
    }
}
