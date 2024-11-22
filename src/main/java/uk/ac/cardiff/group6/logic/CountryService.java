package uk.ac.cardiff.group6.logic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uk.ac.cardiff.group6.models.datamodel.CountryTableModel;
import uk.ac.cardiff.group6.repositories.CountryRepository;

import java.util.List;

@Service
public class CountryService {
    private final CountryRepository countryRepository;

    @Autowired
    public CountryService(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;
    }

    public List<CountryTableModel> searchMasterCountry(String countryName) {
        // Search for the country in the database
        return countryRepository.searchCountryByName(countryName);
    }
}
