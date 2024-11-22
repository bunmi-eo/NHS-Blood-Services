package uk.ac.cardiff.group6.logic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uk.ac.cardiff.group6.models.web.SearchMasterCountryRegionWeb;
import uk.ac.cardiff.group6.repositories.RegionsRepository;

import java.util.List;

@Service
public class CountryService {
    private final RegionsRepository regionsRepository;

    @Autowired
    public CountryService(RegionsRepository regionsRepository) {
        this.regionsRepository = regionsRepository;
    }

    public List<SearchMasterCountryRegionWeb> searchMasterCountry(String countryName) {
        // Search for the country in the database
        var data = regionsRepository.searchMasterRegionByName(countryName);

        // Convert the data to the web model
        return data.stream().map(region -> new SearchMasterCountryRegionWeb(region.getRegionId(), region.getCountry().getCountryName())).toList();
    }
}
