package uk.ac.cardiff.group6.logic;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import uk.ac.cardiff.group6.logic.CountryService;
import uk.ac.cardiff.group6.models.datamodel.CountryTableModel;
import uk.ac.cardiff.group6.repositories.CountryRepository;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class CountryServiceTests {

    @Autowired
    private CountryService countryService;

    @Autowired
    private CountryRepository countryRepository;

    @Test
    void testSearch() {
        // Add 2 countries to the database
        assertDoesNotThrow(() -> {
            countryRepository.save(new CountryTableModel(0, "CStesting"));
            countryRepository.save(new CountryTableModel(0, "CStest"));
        });

        // Search for the country "Test"
        assertDoesNotThrow(() -> {
            assertEquals(2, countryService.searchForCountry("CStest").size());
        });

        // Search for the country "Testing"
        assertDoesNotThrow(() -> {
            assertEquals(1, countryService.searchForCountry("CStesting").size());
        });

        // Delete the countries from the database
        assertDoesNotThrow(() -> {
            var data = countryRepository.searchCountryByName("CStest");
            countryRepository.delete(data.get(0));
            countryRepository.delete(data.get(1));
        });
    }
}
