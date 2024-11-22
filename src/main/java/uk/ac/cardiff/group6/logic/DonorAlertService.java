package uk.ac.cardiff.group6.logic;

import org.springframework.stereotype.Service;
import uk.ac.cardiff.group6.models.*;
import uk.ac.cardiff.group6.repositories.CountryAlertRepository;
import uk.ac.cardiff.group6.repositories.RegionAlertRepository;
import uk.ac.cardiff.group6.repositories.TravelHistoryRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DonorAlertService {

    private final TravelHistoryRepository travelHistoryRepository;
    private final RegionAlertRepository regionAlertRepository;
    private final CountryAlertRepository countryAlertRepository;

    public DonorAlertService(TravelHistoryRepository travelHistoryRepository,
                             RegionAlertRepository regionAlertRepository,
                             CountryAlertRepository countryAlertRepository) {
        this.travelHistoryRepository = travelHistoryRepository;
        this.regionAlertRepository = regionAlertRepository;
        this.countryAlertRepository = countryAlertRepository;
    }

    public List<Map<String, Object>> getDonorAlerts(Long userId) {
        List<TravelHistory> travelHistories = travelHistoryRepository.findByUserUserId(userId);

        List<Map<String, Object>> result = new ArrayList<>();

        for (TravelHistory history : travelHistories) {
            Map<String, Object> alertDetails = new HashMap<>();

            Region region = history.getRegion();
            Country country = region.getCountry();

            List<RegionAlert> regionAlerts = regionAlertRepository.findByRegionRegionId(region.getRegionId());
            List<CountryAlert> countryAlerts = countryAlertRepository.findByCountryCountryId(country.getCountryId());

            alertDetails.put("region", region.getRegionName());
            alertDetails.put("country", country.getCountryName());
            alertDetails.put("regionAlerts", regionAlerts);
            alertDetails.put("countryAlerts", countryAlerts);

            result.add(alertDetails);
        }

        return result;
    }
}

