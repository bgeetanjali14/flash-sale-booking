package com.geetanjali.flashsale;

import static org.junit.jupiter.api.Assertions.*;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.server.ResponseStatusException;

@SpringBootTest
class BookingServiceTest {
    @Autowired BookingService service;

    @Test
    void onlyOneUserGetsTheSeat() throws Exception {
        Long eventId = service.createEvent("Concert", 1).getId();
        AtomicInteger winners = new AtomicInteger();
        AtomicInteger rejected = new AtomicInteger();
        CountDownLatch start = new CountDownLatch(1);

        try (ExecutorService pool = Executors.newFixedThreadPool(50)) {
            for (int i = 0; i < 1000; i++) {
                String user = "user" + i;
                pool.submit(() -> {
                    start.await();
                    try {
                        service.book(eventId, 1, user);
                        winners.incrementAndGet();
                    } catch (ResponseStatusException e) {
                        rejected.incrementAndGet();
                    }
                    return null;
                });
            }
            start.countDown(); // everyone starts together
        }

        assertEquals(1, winners.get());
        assertEquals(999, rejected.get());
    }

    @Test
    void onlyTheOwnerCanCancel() {
        Long eventId = service.createEvent("Play", 2).getId();
        service.book(eventId, 1, "asha");
        assertThrows(ResponseStatusException.class, () -> service.cancel(eventId, 1, "ravi"));
        service.cancel(eventId, 1, "asha");
        service.book(eventId, 1, "ravi");
    }
}
