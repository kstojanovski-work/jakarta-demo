package com.example.jakartademo.showcase.domain.model;

import java.time.LocalDateTime;

@org.jmolecules.ddd.annotation.AggregateRoot
public class ShowcaseItem {

    private final Long id;
    private final String moduleName;
    private final String title;
    private final String summary;
    private ShowcaseStatus status;
    private final LocalDateTime createdAt;

    public ShowcaseItem(String moduleName, String title, String summary, ShowcaseStatus status) {
        this(null, moduleName, title, summary, status, null);
    }

    private ShowcaseItem(Long id, String moduleName, String title, String summary, ShowcaseStatus status,
            LocalDateTime createdAt) {
        this.id = id;
        this.moduleName = moduleName;
        this.title = title;
        this.summary = summary;
        this.status = status;
        this.createdAt = createdAt;
    }

    public static ShowcaseItem restore(Long id, String moduleName, String title, String summary, ShowcaseStatus status,
            LocalDateTime createdAt) {
        return new ShowcaseItem(id, moduleName, title, summary, status, createdAt);
    }

    public void advance() {
        status = status.advance();
    }

    public Long getId() {
        return id;
    }

    public String getModuleName() {
        return moduleName;
    }

    public String getTitle() {
        return title;
    }

    public String getSummary() {
        return summary;
    }

    public ShowcaseStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
