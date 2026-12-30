package com.geetanjali.flashsale;

import java.util.List;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

public interface SeatRepository extends JpaRepository<Seat, Long> {

    List<Seat> findByEventIdOrderBySeatNumber(Long eventId);

    boolean existsByEventIdAndSeatNumber(Long eventId, int seatNumber);

    // The most important query in the project.
    // "Check if free" and "book it" happen in ONE statement, so two users cannot both win.
    // Returns 1 if this user got the seat, 0 if it was already taken.
    @Modifying
    @Query("update Seat s set s.bookedBy = :user "
         + "where s.eventId = :eventId and s.seatNumber = :seat and s.bookedBy is null")
    int book(@Param("eventId") Long eventId, @Param("seat") int seat, @Param("user") String user);

    // Only the person who booked the seat can cancel it.
    @Modifying
    @Query("update Seat s set s.bookedBy = null "
         + "where s.eventId = :eventId and s.seatNumber = :seat and s.bookedBy = :user")
    int cancel(@Param("eventId") Long eventId, @Param("seat") int seat, @Param("user") String user);
}
