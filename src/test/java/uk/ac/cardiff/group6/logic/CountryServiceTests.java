package uk.ac.cardiff.group6.logic;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@Sql(scripts = "/import-test.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD) // Load test data
@Sql(scripts = "/cleanup-test.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD) // Clean up after tests
public class CountryServiceTests {

    @Autowired
    private CountryService countryService;

    @Test
    void testSearch() {
        // Search for the country "Test"
        assertEquals(2, countryService.searchForCountry("test").size());

        // Search for the country "Testing"
        assertEquals(1, countryService.searchForCountry("testing").size());
    }
}
