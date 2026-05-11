package com.example.jakartademo.showcase.infrastructure.persistence;

import com.example.jakartademo.showcase.domain.model.ShowcaseItem;
import com.example.jakartademo.showcase.domain.model.ShowcaseStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "showcase_items")
class ShowcaseItemEntity {

    @Id
    @SequenceGenerator(name = "showcase_seq", sequenceName = "showcase_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "showcase_seq")
    private Long id;

    @Column(nullable = false, length = 40)
    private String moduleName;

    @Column(nullable = false, length = 80)
    private String title;

    @Column(nullable = false, length = 240)
    private String summary;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ShowcaseStatus status;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    protected ShowcaseItemEntity() {
    }

    ShowcaseItemEntity(String moduleName, String title, String summary, ShowcaseStatus status) {
        this.moduleName = moduleName;
        this.title = title;
        this.summary = summary;
        this.status = status;
    }

    @PrePersist
    void prePersist() {
        createdAt = LocalDateTime.now();
    }

    void updateFrom(ShowcaseItem item) {
        moduleName = item.getModuleName();
        title = item.getTitle();
        summary = item.getSummary();
        status = item.getStatus();
    }

    ShowcaseItem toDomain() {
        return ShowcaseItem.restore(id, moduleName, title, summary, status, createdAt);
    }
}
