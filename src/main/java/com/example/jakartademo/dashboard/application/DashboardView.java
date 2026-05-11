package com.example.jakartademo.dashboard.application;

import java.util.List;

public record DashboardView(
        String title,
        String message,
        String stack,
        String date,
        String h2JdbcUrl,
        long guestbookEntries,
        long showcaseItems,
        long readyShowcaseItems,
        List<String> modules
) {
}
