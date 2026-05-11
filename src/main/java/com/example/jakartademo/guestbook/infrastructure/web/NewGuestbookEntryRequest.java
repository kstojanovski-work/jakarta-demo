package com.example.jakartademo.guestbook.infrastructure.web;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class NewGuestbookEntryRequest {

    @NotBlank(message = "author must not be blank.")
    @Size(max = 40, message = "author must be at most 40 characters.")
    private String author;

    @NotBlank(message = "message must not be blank.")
    @Size(max = 240, message = "message must be at most 240 characters.")
    private String message;

    public NewGuestbookEntryRequest() {
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
