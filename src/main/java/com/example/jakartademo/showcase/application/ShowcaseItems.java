package com.example.jakartademo.showcase.application;

import com.example.jakartademo.showcase.domain.model.ShowcaseItem;
import com.example.jakartademo.showcase.domain.model.ShowcaseStatus;
import java.util.List;
import org.jmolecules.ddd.annotation.Repository;

@Repository
public interface ShowcaseItems {

    List<ShowcaseItem> findAll();

    ShowcaseItem findById(Long id);

    ShowcaseItem save(String moduleName, String title, String summary, ShowcaseStatus status);

    void update(ShowcaseItem item);

    void deleteAll();

    long count();

    long countByStatus(ShowcaseStatus status);
}
