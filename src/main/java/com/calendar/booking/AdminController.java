package com.calendar.booking;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final BookingService service; private final String adminKey;
    public AdminController(BookingService service, @Value("${app.admin-key}") String adminKey) { this.service = service; this.adminKey = adminKey; }
    @GetMapping("/bookings") public List<BookingResponse> bookings(@RequestHeader("X-Admin-Key") String key) {
        if (!adminKey.equals(key)) throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid admin key.");
        return service.all();
    }
    @DeleteMapping("/bookings/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable java.util.UUID id, @RequestHeader("X-Admin-Key") String key) {
        if (!adminKey.equals(key)) throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid admin key.");
        try { service.delete(id); }
        catch (IllegalArgumentException exception) { throw new ResponseStatusException(HttpStatus.NOT_FOUND, exception.getMessage()); }
    }
}
