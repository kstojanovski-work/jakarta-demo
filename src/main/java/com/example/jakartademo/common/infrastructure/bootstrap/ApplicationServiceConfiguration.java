package com.example.jakartademo.common.infrastructure.bootstrap;

import com.example.jakartademo.dashboard.application.DashboardApplicationService;
import com.example.jakartademo.demo.application.DemoResetApplicationService;
import com.example.jakartademo.guestbook.application.GuestbookApplicationService;
import com.example.jakartademo.guestbook.application.GuestbookDemoDataService;
import com.example.jakartademo.guestbook.application.GuestbookEntries;
import com.example.jakartademo.showcase.application.ShowcaseApplicationService;
import com.example.jakartademo.showcase.application.ShowcaseDemoDataService;
import com.example.jakartademo.showcase.application.ShowcaseItems;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Dependent;
import jakarta.enterprise.inject.Produces;

@ApplicationScoped
public class ApplicationServiceConfiguration {

    @Produces
    @Dependent
    GuestbookApplicationService guestbookApplicationService(GuestbookEntries guestbookEntries) {
        return new GuestbookApplicationService(guestbookEntries);
    }

    @Produces
    @Dependent
    GuestbookDemoDataService guestbookDemoDataService(GuestbookEntries guestbookEntries) {
        return new GuestbookDemoDataService(guestbookEntries);
    }

    @Produces
    @Dependent
    ShowcaseApplicationService showcaseApplicationService(ShowcaseItems showcaseItems) {
        return new ShowcaseApplicationService(showcaseItems);
    }

    @Produces
    @Dependent
    ShowcaseDemoDataService showcaseDemoDataService(ShowcaseItems showcaseItems) {
        return new ShowcaseDemoDataService(showcaseItems);
    }

    @Produces
    @Dependent
    DashboardApplicationService dashboardApplicationService(
            GuestbookApplicationService guestbookApplicationService,
            ShowcaseApplicationService showcaseApplicationService) {
        return new DashboardApplicationService(guestbookApplicationService, showcaseApplicationService);
    }

    @Produces
    @Dependent
    DemoResetApplicationService demoResetApplicationService(
            GuestbookDemoDataService guestbookDemoDataService,
            ShowcaseDemoDataService showcaseDemoDataService) {
        return new DemoResetApplicationService(guestbookDemoDataService, showcaseDemoDataService);
    }
}
