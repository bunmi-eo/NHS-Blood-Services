package uk.ac.cardiff.group6.logic;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Sql(scripts = "/import-test.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD) // Load test data
@Sql(scripts = "/cleanup-test.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD) // Clean up after tests
public class HeaderServiceTests {

    @Autowired
    private HeaderService headerService;

    @Test
    void testSearchReturnsMatchingPages() {
        // Given a query that matches a page
        String query = "home";

        // When the search is performed
        List<String> results = headerService.search(query);

        // Then the result should contain the matching page
        assertEquals(1, results.size());
        assertTrue(results.contains("home"));
    }

    @Test
    void testSearchNoMatches() {
        // Given a query that doesn't match any page
        String query = "nonexistent";

        // When the search is performed
        List<String> results = headerService.search(query);

        // Then the result should be an empty list
        assertTrue(results.isEmpty());
    }

    @Test
    void testSearchCaseInsensitive() {
        // Given a query that matches a page but with different casing
        String query = "HOME";

        // When the search is performed
        List<String> results = headerService.search(query);

        // Then the result should contain the matching page
        assertEquals(1, results.size());
        assertTrue(results.contains("home"));
    }

    @Test
    void testSearchMultipleResults() {
        // Given a query that matches multiple pages
        String query = "form";

        // When the search is performed
        List<String> results = headerService.search(query);

        // Then multiple matching results should be returned
        assertFalse(results.isEmpty());
        assertTrue(results.contains("disease/form"));
    }

    @Test
    void testSearchWithEmptyQuery() {
        // Given an empty query
        String query = "";

        // When the search is performed
        List<String> results = headerService.search(query);

        // Then the result should be an empty list
        assertTrue(results.isEmpty());
    }

    @Test
    void testSearchWithNullQuery() {
        // Given a null query
        String query = null;

        // When the search is performed
        List<String> results = headerService.search(query);

        // Then the result should be an empty list
        assertTrue(results.isEmpty());
    }
}
