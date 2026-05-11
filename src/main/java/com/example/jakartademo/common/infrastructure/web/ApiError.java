package com.example.jakartademo.common.infrastructure.web;

import java.util.List;

public record ApiError(
        int status,
        String error,
        String message,
        String path,
        List<String> details
) {
}
