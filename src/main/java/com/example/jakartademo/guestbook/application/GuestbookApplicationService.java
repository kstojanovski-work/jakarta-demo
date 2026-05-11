package com.example.jakartademo.guestbook.application;

import com.example.jakartademo.application.error.NotFoundException;
import com.example.jakartademo.application.error.ValidationException;
import com.example.jakartademo.guestbook.domain.model.GuestbookEntry;
import java.util.List;
public class GuestbookApplicationService {

    private final GuestbookEntries guestbookEntries;

    public GuestbookApplicationService(GuestbookEntries guestbookEntries) {
        this.guestbookEntries = guestbookEntries;
    }

    public List<GuestbookEntryView> listEntries() {
        return guestbookEntries.findAll().stream()
                .map(this::toView)
                .toList();
    }

    public GuestbookEntryView addEntry(NewGuestbookEntryCommand command) {
        if (command == null) {
            throw new ValidationException("Request body is required.");
        }

        GuestbookEntry createdEntry = guestbookEntries.save(
                normalize(command.author(), "author", 40),
                normalize(command.message(), "message", 240)
        );
        return toView(createdEntry);
    }

    public void deleteEntry(Long id) {
        if (id == null) {
            throw new ValidationException("id must not be null.");
        }

        GuestbookEntry entry = guestbookEntries.findById(id);
        if (entry == null) {
            throw new NotFoundException("Entry not found.");
        }

        guestbookEntries.delete(entry);
    }

    public long countEntries() {
        return guestbookEntries.count();
    }

    private String normalize(String value, String fieldName, int maxLength) {
        if (value == null || value.isBlank()) {
            throw new ValidationException(fieldName + " must not be blank.");
        }

        String normalized = value.trim();
        if (normalized.length() > maxLength) {
            throw new ValidationException(fieldName + " must be at most " + maxLength + " characters.");
        }

        return normalized;
    }

    private GuestbookEntryView toView(GuestbookEntry entry) {
        return new GuestbookEntryView(
                entry.getId(),
                entry.getAuthor(),
                entry.getMessage(),
                entry.getCreatedAt().toString()
        );
    }
}
