package com.geetanjali.flashsale;

import jakarta.persistence.*;

/** One seat of one event. bookedBy is null while the seat is free. */
@Entity
@Table(name = "seats", uniqueConstraints = @UniqueConstraint(columnNames = {"eventId", "seatNumber"}))
public class Seat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long eventId;
    private int seatNumber;
    private String bookedBy;

    protected Seat() {}

    public Seat(Long eventId, int seatNumber) {
        this.eventId = eventId;
        this.seatNumber = seatNumber;
    }

    public Long getId() { return id; }
    public Long getEventId() { return eventId; }
    public int getSeatNumber() { return seatNumber; }
    public String getBookedBy() { return bookedBy; }
}
