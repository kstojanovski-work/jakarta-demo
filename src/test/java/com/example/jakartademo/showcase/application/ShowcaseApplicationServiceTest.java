package com.example.jakartademo.showcase.application;

import com.example.jakartademo.showcase.domain.model.ShowcaseItem;
import com.example.jakartademo.showcase.domain.model.ShowcaseStatus;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ShowcaseApplicationServiceTest {

    @Test
    void showcase_items_advance_until_ready() {
        InMemoryShowcaseItems items = new InMemoryShowcaseItems();
        ShowcaseApplicationService service = new ShowcaseApplicationService(items);
        items.save("guestbook", "Guestbook flow", "CRUD entries with a small persistence-backed UI.", ShowcaseStatus.READY);
        items.save("showcase", "Architecture board", "A second aggregate to make the demo feel more like a mini product.", ShowcaseStatus.IN_PROGRESS);
        items.save("dashboard", "Module overview", "Aggregate counts across modules and show the current system shape.", ShowcaseStatus.DISCOVERY);
        List<ShowcaseItemView> seededItems = service.listItems();
        assertEquals(3, seededItems.size());

        ShowcaseItemView discoveryItem = seededItems.stream()
                .filter(item -> item.status().equals("DISCOVERY"))
                .findFirst()
                .orElseThrow();

        assertEquals("IN_PROGRESS", service.advanceItem(discoveryItem.id()).status());
        assertEquals("READY", service.advanceItem(discoveryItem.id()).status());
        assertEquals("READY", service.advanceItem(discoveryItem.id()).status());
    }

    private static final class InMemoryShowcaseItems implements ShowcaseItems {

        private final List<ShowcaseItem> items = new ArrayList<>();
        private long nextId = 1;

        @Override
        public List<ShowcaseItem> findAll() {
            return List.copyOf(items);
        }

        @Override
        public ShowcaseItem findById(Long id) {
            return items.stream()
                    .filter(item -> item.getId().equals(id))
                    .findFirst()
                    .orElse(null);
        }

        @Override
        public ShowcaseItem save(String moduleName, String title, String summary, ShowcaseStatus status) {
            ShowcaseItem item = ShowcaseItem.restore(nextId++, moduleName, title, summary, status, LocalDateTime.now());
            items.add(item);
            return item;
        }

        @Override
        public void update(ShowcaseItem item) {
        }

        @Override
        public void deleteAll() {
            items.clear();
        }

        @Override
        public long count() {
            return items.size();
        }

        @Override
        public long countByStatus(ShowcaseStatus status) {
            return items.stream().filter(item -> item.getStatus() == status).count();
        }
    }
}
