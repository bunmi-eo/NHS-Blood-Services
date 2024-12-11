// src/main/java/uk/ac/cardiff/group6/logic/DonorAlertService.java
package uk.ac.cardiff.group6.logic;

import org.springframework.stereotype.Service;
import uk.ac.cardiff.group6.models.datamodel.DiseaseAlertsTableModel;
import uk.ac.cardiff.group6.models.datamodel.TravelHistoryTableModel;
import uk.ac.cardiff.group6.repositories.TravelHistoryRepository;
import uk.ac.cardiff.group6.repositories.DiseaseAlertsRepository;

import java.time.LocalDate;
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

        // Initialize a list to store alert details
        List<Map<String, Object>> result = new ArrayList<>();

        // Iterate over each travel history to gather disease alerts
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

            // Filter alerts based on date overlap with the user's travel history
            List<DiseaseAlertsTableModel> overlappingAlerts = filterAlertsByDate(allAlerts, history.getStartDate().toLocalDate(), history.getEndDate().toLocalDate());

            // Add filtered alerts to the result map
            alertDetails.put("region", region != null ? region.getRegionName() : null);
            alertDetails.put("country", country.getCountryName());
            alertDetails.put("diseaseAlerts", overlappingAlerts);

            result.add(alertDetails);
        }

        return result;
    }

    public Map<String, Object> getDonorAlertsWithFlags(Integer userId, String sortOrder) {
        List<Map<String, Object>> alerts = getDonorAlerts(userId);

        // Check if there is no travel history
        boolean noTravelHistory = alerts.isEmpty();

        // Check if any disease alerts were found
        boolean hasDiseaseAlerts = alerts.stream()
                .anyMatch(alert -> !((List<?>) alert.get("diseaseAlerts")).isEmpty());

        // Sort alerts by country name
        alerts.sort((alert1, alert2) -> {
            String country1 = (String) alert1.get("country");
            String country2 = (String) alert2.get("country");
            return "asc".equals(sortOrder) ? country1.compareTo(country2) : country2.compareTo(country1);
        });

        return Map.of(
                "alerts", alerts,
                "noTravelHistory", noTravelHistory,
                "hasDiseaseAlerts", hasDiseaseAlerts,
                "sortOrder", sortOrder
        );
    }

    private List<DiseaseAlertsTableModel> filterAlertsByDate(List<DiseaseAlertsTableModel> alerts, LocalDate travelStartDate, LocalDate travelEndDate) {
        List<DiseaseAlertsTableModel> filteredAlerts = new ArrayList<>();

        for (DiseaseAlertsTableModel alert : alerts) {
            LocalDate alertStartDate = alert.getStartDate().toLocalDate();
            LocalDate alertEndDate = alert.getEndDate() != null ? alert.getEndDate().toLocalDate() : LocalDate.of(9999, 12, 31);

            // Check if the alert's date range overlaps with the travel history date range
            if ((alertStartDate.isBefore(travelEndDate) || alertStartDate.isEqual(travelEndDate)) &&
                    (alertEndDate.isAfter(travelStartDate) || alertEndDate.isEqual(travelStartDate))) {
                filteredAlerts.add(alert);
            }
        }

        return filteredAlerts;
    }
}