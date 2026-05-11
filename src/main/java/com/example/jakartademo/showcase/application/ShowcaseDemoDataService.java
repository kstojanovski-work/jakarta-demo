package com.example.jakartademo.showcase.application;

import com.example.jakartademo.showcase.domain.model.ShowcaseStatus;
public class ShowcaseDemoDataService {

    private final ShowcaseItems showcaseItems;

    public ShowcaseDemoDataService(ShowcaseItems showcaseItems) {
        this.showcaseItems = showcaseItems;
    }

    public void seedIfEmpty() {
        if (showcaseItems.count() == 0) {
            seedDefaultItems();
        }
    }

    public void resetToDemoState() {
        showcaseItems.deleteAll();
        seedDefaultItems();
    }

    private void seedDefaultItems() {
        showcaseItems.save("guestbook", "Guestbook flow", "CRUD entries with a small persistence-backed UI.",
                ShowcaseStatus.READY);
        showcaseItems.save("showcase", "Architecture board", "A second aggregate to make the demo feel more like a mini product.",
                ShowcaseStatus.IN_PROGRESS);
        showcaseItems.save("dashboard", "Module overview", "Aggregate counts across modules and show the current system shape.",
                ShowcaseStatus.DISCOVERY);
    }
}
