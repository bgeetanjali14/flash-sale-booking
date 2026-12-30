package com.geetanjali.flashsale;

import java.util.List;
import java.util.stream.IntStream;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

/** The business rules live here. */
@Service
public class BookingService {
    private final EventRepository events;
    private final SeatRepository seats;

    public BookingService(EventRepository events, SeatRepository seats) {
        this.events = events;
        this.seats = seats;
    }

    @Transactional
    public Event createEvent(String name, int seatCount) {
        Event event = events.save(new Event(name));
        seats.saveAll(IntStream.rangeClosed(1, seatCount)
                .mapToObj(n -> new Seat(event.getId(), n))
                .toList());
        return event;
    }

    public List<Event> allEvents() {
        return events.findAll();
    }

    public List<Seat> seatsOf(Long eventId) {
        if (!events.existsById(eventId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Event not found");
        }
        return seats.findByEventIdOrderBySeatNumber(eventId);
    }

    @Transactional
    public void book(Long eventId, int seatNumber, String user) {
        if (seats.book(eventId, seatNumber, user) == 1) return;
        if (!seats.existsByEventIdAndSeatNumber(eventId, seatNumber)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Seat not found");
        }
        throw new ResponseStatusException(HttpStatus.CONFLICT, "Seat already booked");
    }

    @Transactional
    public void cancel(Long eventId, int seatNumber, String user) {
        if (seats.cancel(eventId, seatNumber, user) == 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "You have not booked this seat");
        }
    }
}
