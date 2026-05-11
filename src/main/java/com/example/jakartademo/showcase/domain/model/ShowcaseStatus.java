package com.example.jakartademo.showcase.domain.model;

import org.jmolecules.ddd.annotation.ValueObject;

@ValueObject
public enum ShowcaseStatus {
    DISCOVERY,
    IN_PROGRESS,
    READY;

    public ShowcaseStatus advance() {
        return switch (this) {
            case DISCOVERY -> IN_PROGRESS;
            case IN_PROGRESS, READY -> READY;
        };
    }
}
