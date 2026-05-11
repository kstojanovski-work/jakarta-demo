package com.example.jakartademo.showcase.infrastructure.persistence;

import com.example.jakartademo.showcase.application.ShowcaseItems;
import com.example.jakartademo.showcase.domain.model.ShowcaseItem;
import com.example.jakartademo.showcase.domain.model.ShowcaseStatus;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@ApplicationScoped
public class JpaShowcaseItems implements ShowcaseItems {

    @PersistenceContext(unitName = "demoPU")
    EntityManager entityManager;

    @Override
    public List<ShowcaseItem> findAll() {
        return entityManager.createQuery(
                        "select item from ShowcaseItemEntity item order by item.createdAt asc",
                        ShowcaseItemEntity.class)
                .getResultList().stream()
                .map(ShowcaseItemEntity::toDomain)
                .toList();
    }

    @Override
    public ShowcaseItem findById(Long id) {
        ShowcaseItemEntity item = entityManager.find(ShowcaseItemEntity.class, id);
        return item == null ? null : item.toDomain();
    }

    @Override
    public ShowcaseItem save(String moduleName, String title, String summary, ShowcaseStatus status) {
        ShowcaseItemEntity item = new ShowcaseItemEntity(moduleName, title, summary, status);
        entityManager.persist(item);
        return item.toDomain();
    }

    @Override
    public void update(ShowcaseItem item) {
        ShowcaseItemEntity managedItem = entityManager.find(ShowcaseItemEntity.class, item.getId());
        if (managedItem != null) {
            managedItem.updateFrom(item);
        }
    }

    @Override
    public void deleteAll() {
        entityManager.createQuery("delete from ShowcaseItemEntity showcaseItem").executeUpdate();
    }

    @Override
    public long count() {
        return entityManager.createQuery("select count(showcaseItem) from ShowcaseItemEntity showcaseItem", Long.class)
                .getSingleResult();
    }

    @Override
    public long countByStatus(ShowcaseStatus status) {
        return entityManager.createQuery(
                        "select count(showcaseItem) from ShowcaseItemEntity showcaseItem where showcaseItem.status = :status",
                        Long.class)
                .setParameter("status", status)
                .getSingleResult();
    }
}
