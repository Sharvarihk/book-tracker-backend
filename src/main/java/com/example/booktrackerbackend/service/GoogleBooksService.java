package com.example.booktrackerbackend.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class GoogleBooksService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper mapper = new ObjectMapper();
    @org.springframework.beans.factory.annotation.Value("${google.books.api.key}")
    private String API_KEY;

    public List<Map<String, Object>> search(String query) {
        String url = "https://www.googleapis.com/books/v1/volumes?q="
                + query.replace(" ", "+")
                + "&key=" + API_KEY;
        List<Map<String, Object>> results = new ArrayList<>();

        try {
            String response = restTemplate.getForObject(url, String.class);
            System.out.println("GOOGLE RESPONSE: " + response);
            JsonNode root = mapper.readTree(response);
            JsonNode items = root.path("items");

            for (JsonNode item : items) {
                JsonNode info = item.path("volumeInfo");
                Map<String, Object> book = new HashMap<>();
                book.put("googleBooksId", item.path("id").asText());
                book.put("title", info.path("title").asText("Unknown title"));

                JsonNode authors = info.path("authors");
                book.put("author", authors.isArray() && authors.size() > 0 ? authors.get(0).asText() : "Unknown author");

                JsonNode categories = info.path("categories");
                book.put("genre", categories.isArray() && categories.size() > 0 ? categories.get(0).asText() : "Unknown");

                book.put("totalPages", info.path("pageCount").asInt(0));
                book.put("coverImageUrl", info.path("imageLinks").path("thumbnail").asText(""));

                results.add(book);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }

        return results;
    }
}