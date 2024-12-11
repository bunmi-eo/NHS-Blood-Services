package uk.ac.cardiff.group6.logic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uk.ac.cardiff.group6.models.datamodel.CountryTableModel;
import uk.ac.cardiff.group6.repositories.CountryRepository;

import java.util.List;

/**
 * Service for the country.
 */
@Service
public class CountryService {
    private final CountryRepository countryRepository;

    /**
     * Constructor for the country service.
     * @param countryRepository The country repository.
     */
    @Autowired
    public CountryService(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;
    }

    /**
     * Search for a country by name.
     * @param countryName The name of the country.
     * @return The list of country table model.
     */
    public List<CountryTableModel> searchForCountry(String countryName) {
        // Search for the country in the database
        return countryRepository.searchCountryByName(countryName);
    }
}
