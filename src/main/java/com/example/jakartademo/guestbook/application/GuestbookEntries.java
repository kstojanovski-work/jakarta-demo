package com.example.jakartademo.guestbook.application;

import com.example.jakartademo.guestbook.domain.model.GuestbookEntry;
import java.util.List;
import org.jmolecules.ddd.annotation.Repository;

@Repository
public interface GuestbookEntries {

    List<GuestbookEntry> findAll();

    GuestbookEntry save(String author, String message);

    GuestbookEntry findById(Long id);

    void delete(GuestbookEntry entry);

    void deleteAll();

    long count();
}
