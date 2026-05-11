package com.example.jakartademo.guestbook.domain.model;

import java.time.LocalDateTime;

@org.jmolecules.ddd.annotation.AggregateRoot
public class GuestbookEntry {

    private final Long id;
    private final String author;
    private final String message;
    private final LocalDateTime createdAt;

    public GuestbookEntry(String author, String message) {
        this(null, author, message, null);
    }

    private GuestbookEntry(Long id, String author, String message, LocalDateTime createdAt) {
        this.id = id;
        this.author = author;
        this.message = message;
        this.createdAt = createdAt;
    }

    public static GuestbookEntry restore(Long id, String author, String message, LocalDateTime createdAt) {
        return new GuestbookEntry(id, author, message, createdAt);
    }

    public Long getId() {
        return id;
    }

    public String getAuthor() {
        return author;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
