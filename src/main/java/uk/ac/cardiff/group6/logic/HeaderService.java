package uk.ac.cardiff.group6.logic;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class HeaderService {

    // Can only search for these pages
    private final List<String> pages = List.of(
            "home",
            "disease/form",
            "screening/questionnaire/travel",
            "DonorAlerts/1"
    );

    public List<String> search(String query) {
        if (query == null || query.trim().isEmpty()) {
            return new ArrayList<>();
        }

        // Checking if the query matches any page
        List<String> results = new ArrayList<>();
        for (String page : pages) {
            if (page.toLowerCase().contains(query.toLowerCase())) {
                results.add(page);
            }
        }

        return results;
    }
}
