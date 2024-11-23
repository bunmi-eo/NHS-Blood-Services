package uk.ac.cardiff.group6.repositories;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static uk.ac.cardiff.group6.DatabaseTestConditions.checkUser;
import uk.ac.cardiff.group6.models.datamodel.CountryTableModel;
import uk.ac.cardiff.group6.models.datamodel.TravelHistoryTableModel;
import uk.ac.cardiff.group6.models.form.TravelQuestionnaireForm;

@SpringBootTest
public class TravelHistoryRepositoryTests {
    @Autowired
    private TravelHistoryRepository travelHistoryRepository;

    @Autowired
    private CountryRepository countryRepository;

    @Autowired
    private UserRepository userRepository;

    @Test
    void testCheckIfExistsQuery() {
        // Create a test user
        checkUser(userRepository);

        // Create a test country
        assertDoesNotThrow(() -> {
            countryRepository.save(new CountryTableModel(0, "THR-Etest"));
        });

        // Get the country ID
        var country = countryRepository.searchCountryByName("THR-Etest");

        // Insert travel data for the user with the ID 1
        assertDoesNotThrow(() -> {
            travelHistoryRepository.save(new TravelHistoryTableModel(
                    0,
                    userRepository.findById(1).get(),
                    country.get(0),
                    null,
                    java.sql.Date.valueOf("2024-11-14"),
                    java.sql.Date.valueOf("2024-11-22")
            ));
        });

        // Check if the travel data exists
        assertEquals(1, travelHistoryRepository.checkIfExists(new TravelQuestionnaireForm.TravelArea(
                country.get(0).getCountryId(),
                null,
                java.sql.Date.valueOf("2024-11-14"),
                java.sql.Date.valueOf("2024-11-22")
        )));

        // Delete the travel data
        assertDoesNotThrow(() -> {
            var data = travelHistoryRepository.searchTravelHistoryByCountryId(country.get(0).getCountryId());
            travelHistoryRepository.delete(data.get(0));
        });

        // Delete the country
        assertDoesNotThrow(() -> {
            countryRepository.delete(country.get(0));
        });
    }
}
