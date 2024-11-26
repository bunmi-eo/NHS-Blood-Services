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

        // Check if no travel history exists
        boolean noTravelHistory = travelHistories.isEmpty();

        List<Map<String, Object>> result = new ArrayList<>();

        for (TravelHistoryTableModel history : travelHistories) {
            Map<String, Object> alertDetails = new HashMap<>();
            var region = history.getRegion();
            var country = region != null ? region.getCountry() : history.getCountry();

            // Fetch region alerts only if regions are present, else fetch country alerts
            List<DiseaseAlertsTableModel> allAlerts = new ArrayList<>();

            if (region != null) {
                // If a region is present, fetch disease alerts by region ID
                List<DiseaseAlertsTableModel> regionAlerts = diseaseAlertsRepository.findAlertsByRegionId(region.getRegionId());
                allAlerts.addAll(regionAlerts);
            }

            if (region == null || region.getRegionId() == null) {
                List<DiseaseAlertsTableModel> countryAlerts = diseaseAlertsRepository.findAlertsByCountryId(country.getCountryId());
                allAlerts.addAll(countryAlerts);
            }

            alertDetails.put("region", region != null ? region.getRegionName() : null);
            alertDetails.put("country", country.getCountryName());
            alertDetails.put("diseaseAlerts", allAlerts);

            result.add(alertDetails);
        }

        // Return the result and the flag for no travel history
        return result;
    }

}
