package com.example.jakartademo.dashboard.application;

import com.example.jakartademo.guestbook.application.GuestbookApplicationService;
import com.example.jakartademo.showcase.application.ShowcaseApplicationService;
import java.time.LocalDate;
import java.util.List;
public class DashboardApplicationService {

    private final GuestbookApplicationService guestbookApplicationService;

    private final ShowcaseApplicationService showcaseApplicationService;

    public DashboardApplicationService(GuestbookApplicationService guestbookApplicationService,
            ShowcaseApplicationService showcaseApplicationService) {
        this.guestbookApplicationService = guestbookApplicationService;
        this.showcaseApplicationService = showcaseApplicationService;
    }

    public DashboardView loadDashboard() {
        String h2JdbcUrl = resolveH2JdbcUrl();
        return new DashboardView(
                "Jakarta Demo Modulith",
                "A small Jakarta demo shaped into domain modules with jMolecules and onion architecture.",
                "Jakarta EE, CDI, JPA, H2, jMolecules, ArchUnit, and a plain frontend.",
                LocalDate.now().toString(),
                h2JdbcUrl,
                guestbookApplicationService.countEntries(),
                showcaseApplicationService.countItems(),
                showcaseApplicationService.countReadyItems(),
                List.of("dashboard", "guestbook", "showcase")
        );
    }

    private String resolveH2JdbcUrl() {
        String httpPort = System.getProperty("default_http_port", "9080");
        String h2UrlSuffix = System.getProperty("h2_url_suffix", ";AUTO_SERVER=TRUE");
        return "jdbc:h2:file:./jakartademo-db-flyway-%s%s".formatted(httpPort, h2UrlSuffix);
    }
}
