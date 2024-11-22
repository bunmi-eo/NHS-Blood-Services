package uk.ac.cardiff.group6.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import uk.ac.cardiff.group6.logic.CountryService;
import uk.ac.cardiff.group6.models.web.SearchMasterCountryRegionWeb;

import java.util.List;

@RestController
@RequestMapping("/api/country")
public class CountryApiController {
    private final CountryService countryService;

    @Autowired
    public CountryApiController(CountryService countryService) {
        this.countryService = countryService;
    }

    @GetMapping("/search/{countryName}")
    public List<SearchMasterCountryRegionWeb> searchCountry(@PathVariable String countryName) {
        return countryService.searchMasterCountry(countryName);
    }
}
