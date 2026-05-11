package com.example.jakartademo.guestbook.infrastructure.bootstrap;

import com.example.jakartademo.guestbook.application.GuestbookDemoDataService;
import jakarta.annotation.Priority;
import jakarta.annotation.Resource;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Initialized;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import javax.sql.DataSource;
import org.flywaydb.core.Flyway;

@ApplicationScoped
public class GuestbookDemoDataInitializer {

    @Inject
    GuestbookDemoDataService guestbookDemoDataService;

    @Resource(lookup = "jdbc/jakartaDemoDb")
    DataSource dataSource;

    public void migrateSchema(@Observes @Priority(10) @Initialized(ApplicationScoped.class) Object event) {
        Flyway.configure()
                .dataSource(dataSource)
                .locations("classpath:db/migration")
                .load()
                .migrate();
    }

    @Transactional
    public void seedDemoData(@Observes @Priority(20) @Initialized(ApplicationScoped.class) Object event) {
        guestbookDemoDataService.seedIfEmpty();
    }
}
