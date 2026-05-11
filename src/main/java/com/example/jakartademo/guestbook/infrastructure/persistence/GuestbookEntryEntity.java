package com.example.jakartademo.guestbook.infrastructure.persistence;

import com.example.jakartademo.guestbook.domain.model.GuestbookEntry;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "guestbook_entries")
class GuestbookEntryEntity {

    @Id
    @SequenceGenerator(name = "guestbook_seq", sequenceName = "guestbook_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "guestbook_seq")
    private Long id;

    @Column(nullable = false, length = 40)
    private String author;

    @Column(nullable = false, length = 240)
    private String message;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    protected GuestbookEntryEntity() {
    }

    GuestbookEntryEntity(String author, String message) {
        this.author = author;
        this.message = message;
    }

    @PrePersist
    void prePersist() {
        createdAt = LocalDateTime.now();
    }

    GuestbookEntry toDomain() {
        return GuestbookEntry.restore(id, author, message, createdAt);
    }
}
