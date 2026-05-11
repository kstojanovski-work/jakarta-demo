package com.example.jakartademo.guestbook.infrastructure.persistence;

import com.example.jakartademo.guestbook.application.GuestbookEntries;
import com.example.jakartademo.guestbook.domain.model.GuestbookEntry;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@ApplicationScoped
public class JpaGuestbookEntries implements GuestbookEntries {

    @PersistenceContext(unitName = "demoPU")
    EntityManager entityManager;

    @Override
    public List<GuestbookEntry> findAll() {
        return entityManager.createQuery(
                        "select guestbookEntry from GuestbookEntryEntity guestbookEntry order by guestbookEntry.createdAt desc",
                        GuestbookEntryEntity.class)
                .getResultList().stream()
                .map(GuestbookEntryEntity::toDomain)
                .toList();
    }

    @Override
    public GuestbookEntry save(String author, String message) {
        GuestbookEntryEntity entry = new GuestbookEntryEntity(author, message);
        entityManager.persist(entry);
        return entry.toDomain();
    }

    @Override
    public GuestbookEntry findById(Long id) {
        GuestbookEntryEntity entry = entityManager.find(GuestbookEntryEntity.class, id);
        return entry == null ? null : entry.toDomain();
    }

    @Override
    public void delete(GuestbookEntry entry) {
        GuestbookEntryEntity managedEntry = entityManager.find(GuestbookEntryEntity.class, entry.getId());
        if (managedEntry != null) {
            entityManager.remove(managedEntry);
        }
    }

    @Override
    public void deleteAll() {
        entityManager.createQuery("delete from GuestbookEntryEntity guestbookEntry").executeUpdate();
    }

    @Override
    public long count() {
        return entityManager.createQuery("select count(guestbookEntry) from GuestbookEntryEntity guestbookEntry", Long.class)
                .getSingleResult();
    }
}
