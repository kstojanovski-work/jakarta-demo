package com.example.jakartademo.guestbook.application;

public record GuestbookEntryView(
        Long id,
        String author,
        String message,
        String createdAt
) {
}
