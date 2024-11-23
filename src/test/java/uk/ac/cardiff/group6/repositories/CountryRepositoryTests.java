package uk.ac.cardiff.group6.repositories;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import uk.ac.cardiff.group6.models.datamodel.CountryTableModel;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class CountryRepositoryTests {
    @Autowired
    private CountryRepository countryRepository;

    @Test
    void testSearchCountryByNameQuery() {
        // Create 2 test countries
        assertDoesNotThrow(() -> {
            countryRepository.save(new CountryTableModel(0, "CRtesting"));
            countryRepository.save(new CountryTableModel(0, "CRtest"));
        });

        // Test the search query
        assertEquals(2, countryRepository.searchCountryByName("CRtest").size());

        // Delete the countries from the database
        assertDoesNotThrow(() -> {
            // Get the data
            var data = countryRepository.searchCountryByName("CRtest");

            // Delete the data
            countryRepository.delete(data.get(0));
            countryRepository.delete(data.get(1));
        });
    }
}
