package uk.ac.cardiff.group6.logic;

import org.springframework.stereotype.Service;
import uk.ac.cardiff.group6.models.datamodel.DiseaseAlertsTableModel;
import uk.ac.cardiff.group6.models.datamodel.TravelHistoryTableModel;
import uk.ac.cardiff.group6.repositories.TravelHistoryRepository;
import uk.ac.cardiff.group6.repositories.DiseaseAlertsRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DonorAlertService {

    private final TravelHistoryRepository travelHistoryRepository;
    private final DiseaseAlertsRepository diseaseAlertsRepository;

    public DonorAlertService(TravelHistoryRepository travelHistoryRepository,
                             DiseaseAlertsRepository diseaseAlertsRepository) {
        this.travelHistoryRepository = travelHistoryRepository;
        this.diseaseAlertsRepository = diseaseAlertsRepository;
    }

    public List<Map<String, Object>> getDonorAlerts(Integer userId) {
        // Fetch travel histories by user ID
        List<TravelHistoryTableModel> travelHistories = travelHistoryRepository.findByUserId(userId);

        List<Map<String, Object>> result = new ArrayList<>();

        for (TravelHistoryTableModel history : travelHistories) {
            Map<String, Object> alertDetails = new HashMap<>();

            var region = history.getRegion();
            var country = region != null ? region.getCountry() : history.getCountry();

            // Fetch disease alerts
            List<DiseaseAlertsTableModel> regionAlerts = region != null
                    ? diseaseAlertsRepository.findAlertsByRegionId(region.getRegionId())
                    : new ArrayList<>();
            List<DiseaseAlertsTableModel> countryAlerts = diseaseAlertsRepository.findAlertsByCountryId(country.getCountryId());

            // Combine region and country alerts
            List<DiseaseAlertsTableModel> allAlerts = new ArrayList<>();
            allAlerts.addAll(regionAlerts);
            allAlerts.addAll(countryAlerts);


            alertDetails.put("region", region != null ? region.getRegionName() : null);
            alertDetails.put("country", country.getCountryName());
            alertDetails.put("diseaseAlerts", allAlerts);

            result.add(alertDetails);
        }

        return result;
    }
}
