package uk.ac.cardiff.group6.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import uk.ac.cardiff.group6.logic.CountryService;
import uk.ac.cardiff.group6.models.datamodel.CountryTableModel;

import java.util.List;

/**
 * API controller for the country.
 */
@RestController
@RequestMapping("/api/country")
public class CountryApiController {
    private final CountryService countryService;

    /**
     * Constructor for the country API controller.
     * @param countryService The country service.
     */
    @Autowired
    public CountryApiController(CountryService countryService) {
        this.countryService = countryService;
    }

    /**
     * Method that facilitates the searching of a country by name.
     * @param countryName The name of the country.
     * @return The list of country table model.
     */
    @GetMapping("/search/{countryName}")
    public List<CountryTableModel> searchCountry(@PathVariable String countryName) {
        return countryService.searchForCountry(countryName);
    }
}
