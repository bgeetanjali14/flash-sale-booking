package com.geetanjali.flashsale;

import jakarta.persistence.*;

/** A show or concert. Saved as a row in the "events" table. */
@Entity
@Table(name = "events")
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    protected Event() {} // JPA needs an empty constructor

    public Event(String name) {
        this.name = name;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
}
