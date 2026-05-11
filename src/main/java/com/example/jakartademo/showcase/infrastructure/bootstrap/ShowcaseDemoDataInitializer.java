package com.example.jakartademo.showcase.infrastructure.bootstrap;

import com.example.jakartademo.showcase.application.ShowcaseDemoDataService;
import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Initialized;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class ShowcaseDemoDataInitializer {

    @Inject
    ShowcaseDemoDataService showcaseDemoDataService;

    @Transactional
    public void seedDemoData(@Observes @Priority(100) @Initialized(ApplicationScoped.class) Object event) {
        showcaseDemoDataService.seedIfEmpty();
    }
}
