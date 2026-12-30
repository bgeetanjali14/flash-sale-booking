package com.geetanjali.flashsale;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.security.Principal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

/** Receives HTTP requests and passes them to the service. */
@RestController
@RequestMapping("/events")
public class BookingController {

    public record NewEvent(@NotBlank String name, @Min(1) @Max(1000) int seatCount) {}

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Event create(@Valid @RequestBody NewEvent body) {
        return service.createEvent(body.name(), body.seatCount());
    }

    @GetMapping
    public List<Event> events() {
        return service.allEvents();
    }

    @GetMapping("/{eventId}/seats")
    public List<Seat> seats(@PathVariable Long eventId) {
        return service.seatsOf(eventId);
    }

    // The user name comes from the login, never from the request body.
    @PostMapping("/{eventId}/seats/{seatNumber}/book")
    public void book(@PathVariable Long eventId, @PathVariable int seatNumber, Principal principal) {
        service.book(eventId, seatNumber, principal.getName());
    }

    @PostMapping("/{eventId}/seats/{seatNumber}/cancel")
    public void cancel(@PathVariable Long eventId, @PathVariable int seatNumber, Principal principal) {
        service.cancel(eventId, seatNumber, principal.getName());
    }
}
