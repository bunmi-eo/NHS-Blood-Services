package uk.ac.cardiff.group6.repositories;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.springframework.test.context.jdbc.Sql;
import uk.ac.cardiff.group6.models.form.TravelQuestionnaireForm;

@SpringBootTest
@Sql(scripts = "/import-test.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD) // Load test data
@Sql(scripts = "/cleanup-test.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD) // Clean up after tests
public class TravelHistoryRepositoryTests {
    @Autowired
    private TravelHistoryRepository travelHistoryRepository;

    @Autowired
    private CountryRepository countryRepository;

    @Test
    void testCheckIfExistsQuery() {
        // Get the country ID
        var country = countryRepository.searchCountryByName("test");

        // Check if the travel data exists
        assertEquals(1, travelHistoryRepository.checkIfExists(new TravelQuestionnaireForm.TravelArea(
                country.get(0).getCountryId(),
                null,
                java.sql.Date.valueOf("2024-11-14"),
                java.sql.Date.valueOf("2024-11-22")
        )));
    }
}
