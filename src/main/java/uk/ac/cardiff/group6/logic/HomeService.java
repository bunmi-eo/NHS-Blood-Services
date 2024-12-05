package uk.ac.cardiff.group6.logic;


import org.springframework.stereotype.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uk.ac.cardiff.group6.repositories.HomeRepository;
@Service
public class HomeService {

    @Autowired
    private HomeRepository homeRepository;

    public long countDistinctCountriesWithDiseases() {
        return homeRepository.countDistinctCountriesWithDiseases();
    }

}
