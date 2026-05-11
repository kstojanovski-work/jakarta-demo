package com.example.jakartademo.guestbook.infrastructure.web;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.UUID;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GuestbookApiIT {

    private static final HttpClient HTTP_CLIENT = HttpClient.newHttpClient();
    private static final String BASE_URL = System.getProperty("test.baseUrl", "http://localhost:9085");

    @BeforeAll
    static void waitForApplication() throws Exception {
        long deadline = System.nanoTime() + Duration.ofSeconds(30).toNanos();

        while (System.nanoTime() < deadline) {
            try {
                HttpRequest request = HttpRequest.newBuilder(URI.create(BASE_URL + "/api/dashboard"))
                        .GET()
                        .build();
                HttpResponse<String> response = HTTP_CLIENT.send(request, HttpResponse.BodyHandlers.ofString());
                if (response.statusCode() == 200 && response.body().contains("\"title\"")) {
                    return;
                }
            } catch (IOException exception) {
                // Keep polling until the application is fully reachable.
            }

            Thread.sleep(500);
        }

        throw new IllegalStateException("Application did not become ready at " + BASE_URL);
    }

    @Test
    void creating_an_entry_returns_201_and_persists_the_payload() throws IOException, InterruptedException {
        String uniqueValue = UUID.randomUUID().toString().substring(0, 8);
        String json = """
                {
                  "author": "%s",
                  "message": "%s"
                }
                """.formatted(uniqueValue, uniqueValue + " message");

        HttpResponse<String> response = post("/api/entries", json);

        assertEquals(201, response.statusCode());
        assertTrue(response.body().contains("\"author\":\"" + uniqueValue + "\""));
        assertTrue(response.body().contains("\"message\":\"" + uniqueValue + " message\""));
    }

    @Test
    void invalid_payload_returns_a_json_validation_error() throws IOException, InterruptedException {
        HttpResponse<String> response = post("/api/entries", """
                {
                  "author": " ",
                  "message": ""
                }
                """);

        assertEquals(400, response.statusCode());
        assertTrue(response.body().contains("\"error\":\"Bad Request\""));
        assertTrue(response.body().contains("\"message\":\"Validation failed.\""));
        assertTrue(response.body().contains("entries"));
        assertTrue(response.body().contains("author must not be blank."));
        assertTrue(response.body().contains("message must not be blank."));
    }

    @Test
    void reset_demo_restores_seeded_content() throws IOException, InterruptedException {
        String uniqueValue = UUID.randomUUID().toString().substring(0, 8);
        HttpResponse<String> createResponse = post("/api/entries", """
                {
                  "author": "%s",
                  "message": "%s"
                }
                """.formatted(uniqueValue, uniqueValue + " message"));

        assertEquals(201, createResponse.statusCode());

        HttpResponse<String> resetResponse = post("/api/demo/reset", "");

        assertEquals(204, resetResponse.statusCode());

        HttpResponse<String> entriesResponse = get("/api/entries");
        assertEquals(200, entriesResponse.statusCode());
        assertTrue(entriesResponse.body().contains("\"author\":\"Demo User\""));
        assertFalse(entriesResponse.body().contains(uniqueValue + " message"));

        HttpResponse<String> showcaseResponse = get("/api/showcase");
        assertEquals(200, showcaseResponse.statusCode());
        assertTrue(showcaseResponse.body().contains("\"title\":\"Guestbook flow\""));
        assertTrue(showcaseResponse.body().contains("\"title\":\"Architecture board\""));
        assertTrue(showcaseResponse.body().contains("\"title\":\"Module overview\""));
        assertTrue(showcaseResponse.body().contains("\"status\":\"DISCOVERY\""));
        assertTrue(showcaseResponse.body().contains("\"status\":\"IN_PROGRESS\""));
        assertTrue(showcaseResponse.body().contains("\"status\":\"READY\""));
    }

    private HttpResponse<String> get(String path) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder(URI.create(BASE_URL + path))
                .GET()
                .build();

        return HTTP_CLIENT.send(request, HttpResponse.BodyHandlers.ofString());
    }

    private HttpResponse<String> post(String path, String json) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder(URI.create(BASE_URL + path))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        return HTTP_CLIENT.send(request, HttpResponse.BodyHandlers.ofString());
    }
}
