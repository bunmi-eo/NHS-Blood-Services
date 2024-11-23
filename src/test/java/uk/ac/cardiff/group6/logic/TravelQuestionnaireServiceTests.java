package uk.ac.cardiff.group6.logic;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import uk.ac.cardiff.group6.models.datamodel.CountryTableModel;
import uk.ac.cardiff.group6.models.form.TravelQuestionnaireForm;
import uk.ac.cardiff.group6.repositories.CountryRepository;
import uk.ac.cardiff.group6.repositories.TravelHistoryRepository;
import uk.ac.cardiff.group6.repositories.UserRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static uk.ac.cardiff.group6.DatabaseTestConditions.checkUser;

@SpringBootTest
public class TravelQuestionnaireServiceTests {
    @Autowired
    private TravelQuestionnaireService travelQuestionnaireService;

    @Autowired
    private CountryRepository countryRepository;

    @Autowired
    private TravelHistoryRepository travelHistoryRepository;

    @Autowired
    private UserRepository userRepository;

    @Test
    void insertTravelDataTest() {
        // Check there is a user in the DB with the ID 1, if not forcefully insert one
        checkUser(userRepository);

        // Create 2 test countries
        assertDoesNotThrow(() -> {
            countryRepository.save(new CountryTableModel(0, "TQStesting"));
            countryRepository.save(new CountryTableModel(0, "TQStest"));
        });

        // Get the country IDs for the countries "Testing" and "Test"
        var countryTesting = countryRepository.searchCountryByName("TQStest");

        // Insert travel data for the user with the ID 1
        assertDoesNotThrow(() -> {
            travelQuestionnaireService.saveTravelHistory(new TravelQuestionnaireForm(
                    List.of(new TravelQuestionnaireForm.TravelArea[]{
                            new TravelQuestionnaireForm.TravelArea(
                                    countryTesting.get(0).getCountryId(),
                                    null,
                                    java.sql.Date.valueOf("2024-11-14"),
                                    java.sql.Date.valueOf("2024-11-22")
                            ),
                            new TravelQuestionnaireForm.TravelArea(
                                    countryTesting.get(1).getCountryId(),
                                    null,
                                    java.sql.Date.valueOf("2023-11-14"),
                                    java.sql.Date.valueOf("2023-11-18")
                            )
                    })
            ));
        });

        // Check that the travel data was inserted correctly by checking the country IDs
        assertEquals(1, travelHistoryRepository.checkIfExists(new TravelQuestionnaireForm.TravelArea(
                countryTesting.get(0).getCountryId(),
                null,
                java.sql.Date.valueOf("2024-11-14"),
                java.sql.Date.valueOf("2024-11-22")
        )));
        assertEquals(1, travelHistoryRepository.checkIfExists(new TravelQuestionnaireForm.TravelArea(
                countryTesting.get(1).getCountryId(),
                null,
                java.sql.Date.valueOf("2023-11-14"),
                java.sql.Date.valueOf("2023-11-18")
        )));

        // Insert a duplicate travel data for the user
        assertDoesNotThrow(() -> {
            travelQuestionnaireService.saveTravelHistory(new TravelQuestionnaireForm(
                    List.of(new TravelQuestionnaireForm.TravelArea[]{
                            new TravelQuestionnaireForm.TravelArea(
                                    countryTesting.get(0).getCountryId(),
                                    null,
                                    java.sql.Date.valueOf("2024-11-14"),
                                    java.sql.Date.valueOf("2024-11-22")
                            )
                    })
            ));
        });

        // Check that the duplicate travel data was not inserted
        assertEquals(1, travelHistoryRepository.checkIfExists(new TravelQuestionnaireForm.TravelArea(
                countryTesting.get(0).getCountryId(),
                null,
                java.sql.Date.valueOf("2024-11-14"),
                java.sql.Date.valueOf("2024-11-22")
        )));

        // Delete the travel data created using the country IDs
        assertDoesNotThrow(() -> {
            travelHistoryRepository.deleteAll(travelHistoryRepository.searchTravelHistoryByCountryId(countryTesting.get(0).getCountryId()));
            travelHistoryRepository.deleteAll(travelHistoryRepository.searchTravelHistoryByCountryId(countryTesting.get(1).getCountryId()));
        });

        // Delete the countries created using the country IDs
        assertDoesNotThrow(() -> {
            countryRepository.delete(countryTesting.get(0));
            countryRepository.delete(countryTesting.get(1));
        });
    }
}