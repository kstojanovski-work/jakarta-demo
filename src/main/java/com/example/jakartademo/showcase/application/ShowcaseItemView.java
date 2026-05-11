package com.example.jakartademo.showcase.application;

public record ShowcaseItemView(
        Long id,
        String moduleName,
        String title,
        String summary,
        String status,
        String createdAt
) {
}
