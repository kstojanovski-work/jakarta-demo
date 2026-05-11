package com.example.jakartademo.showcase.application;

import com.example.jakartademo.application.error.NotFoundException;
import com.example.jakartademo.application.error.ValidationException;
import com.example.jakartademo.showcase.domain.model.ShowcaseItem;
import com.example.jakartademo.showcase.domain.model.ShowcaseStatus;
import java.util.List;
public class ShowcaseApplicationService {

    private final ShowcaseItems showcaseItems;

    public ShowcaseApplicationService(ShowcaseItems showcaseItems) {
        this.showcaseItems = showcaseItems;
    }

    public List<ShowcaseItemView> listItems() {
        return showcaseItems.findAll().stream()
                .map(this::toView)
                .toList();
    }

    public AdvanceShowcaseItemResult advanceItem(Long id) {
        if (id == null) {
            throw new ValidationException("id must not be null.");
        }

        ShowcaseItem item = showcaseItems.findById(id);
        if (item == null) {
            throw new NotFoundException("Showcase item not found.");
        }

        item.advance();
        showcaseItems.update(item);
        return new AdvanceShowcaseItemResult(item.getId(), item.getStatus().name());
    }

    public long countItems() {
        return showcaseItems.count();
    }

    public long countReadyItems() {
        return showcaseItems.countByStatus(ShowcaseStatus.READY);
    }

    private ShowcaseItemView toView(ShowcaseItem item) {
        return new ShowcaseItemView(
                item.getId(),
                item.getModuleName(),
                item.getTitle(),
                item.getSummary(),
                item.getStatus().name(),
                item.getCreatedAt().toString()
        );
    }
}
