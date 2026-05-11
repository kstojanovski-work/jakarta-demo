package com.example.jakartademo.guestbook.application;

public class GuestbookDemoDataService {

    private static final String DEMO_AUTHOR = "Demo User";
    private static final String DEMO_MESSAGE = "This guestbook entry is seeded once to make the demo feel alive.";

    private final GuestbookEntries guestbookEntries;

    public GuestbookDemoDataService(GuestbookEntries guestbookEntries) {
        this.guestbookEntries = guestbookEntries;
    }

    public void seedIfEmpty() {
        if (guestbookEntries.count() == 0) {
            seedDefaultEntry();
        }
    }

    public void resetToDemoState() {
        guestbookEntries.deleteAll();
        seedDefaultEntry();
    }

    private void seedDefaultEntry() {
        guestbookEntries.save(DEMO_AUTHOR, DEMO_MESSAGE);
    }
}
