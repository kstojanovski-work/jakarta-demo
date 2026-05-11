package com.example.jakartademo.demo.application;

import com.example.jakartademo.guestbook.application.GuestbookDemoDataService;
import com.example.jakartademo.showcase.application.ShowcaseDemoDataService;
public class DemoResetApplicationService {

    private final GuestbookDemoDataService guestbookDemoDataService;

    private final ShowcaseDemoDataService showcaseDemoDataService;

    public DemoResetApplicationService(GuestbookDemoDataService guestbookDemoDataService,
            ShowcaseDemoDataService showcaseDemoDataService) {
        this.guestbookDemoDataService = guestbookDemoDataService;
        this.showcaseDemoDataService = showcaseDemoDataService;
    }

    public void resetDemo() {
        guestbookDemoDataService.resetToDemoState();
        showcaseDemoDataService.resetToDemoState();
    }
}
