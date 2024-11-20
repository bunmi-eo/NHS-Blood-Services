package uk.ac.cardiff.group6.logic;

import org.springframework.stereotype.Service;
import uk.ac.cardiff.group6.repositories.CountryAlertRepository;
import uk.ac.cardiff.group6.repositories.TravelHistoryRepository;
import uk.ac.cardiff.group6.models.CountryAlert;

import java.util.List;

@Service
public class AlertService {

    private final CountryAlertRepository countryAlertRepository;
    private final TravelHistoryRepository travelHistoryRepository;

    public AlertService(CountryAlertRepository countryAlertRepository, TravelHistoryRepository travelHistoryRepository) {
        this.countryAlertRepository = countryAlertRepository;
        this.travelHistoryRepository = travelHistoryRepository;
    }

    // Find alerts based on travel history
    public List<CountryAlert> getAlertsForUser(Long userID) {
        // Gets list of countries
        List<Long> countryIDs = travelHistoryRepository.getCountryIDsByUser(userID);

        // Get alerts for each country
        return countryAlertRepository.getAlertsByCountryIDs(countryIDs);
    }
}