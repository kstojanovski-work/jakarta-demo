package com.example.jakartademo.guestbook.application;

import com.example.jakartademo.guestbook.domain.model.GuestbookEntry;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class GuestbookApplicationServiceTest {

    @Test
    void listing_entries_returns_an_empty_list_when_nothing_was_seeded_yet() {
        InMemoryGuestbookEntries entries = new InMemoryGuestbookEntries();
        GuestbookApplicationService service = new GuestbookApplicationService(entries);

        assertEquals(List.of(), service.listEntries());
    }

    private static final class InMemoryGuestbookEntries implements GuestbookEntries {

        private final List<GuestbookEntry> entries = new ArrayList<>();
        private long nextId = 1;

        @Override
        public List<GuestbookEntry> findAll() {
            return entries.stream()
                    .sorted(Comparator.comparing(GuestbookEntry::getCreatedAt).reversed())
                    .toList();
        }

        @Override
        public GuestbookEntry save(String author, String message) {
            GuestbookEntry entry = GuestbookEntry.restore(nextId++, author, message, LocalDateTime.now());
            entries.add(entry);
            return entry;
        }

        @Override
        public GuestbookEntry findById(Long id) {
            return entries.stream()
                    .filter(entry -> entry.getId().equals(id))
                    .findFirst()
                    .orElse(null);
        }

        @Override
        public void delete(GuestbookEntry entry) {
            entries.remove(entry);
        }

        @Override
        public void deleteAll() {
            entries.clear();
        }

        @Override
        public long count() {
            return entries.size();
        }
    }
}
