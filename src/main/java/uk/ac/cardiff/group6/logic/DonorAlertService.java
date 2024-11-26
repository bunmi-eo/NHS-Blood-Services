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

    public List<Map<String, Object>> getDonorAlerts(Long userId) {
        List<TravelHistoryTableModel> travelHistories = travelHistoryRepository.findByUserUserId(userId);

        List<Map<String, Object>> result = new ArrayList<>();

        for (TravelHistoryTableModel history : travelHistories) {
            Map<String, Object> alertDetails = new HashMap<>();

            var region = history.getRegion();
            var country = region.getCountry();

            // Fetch disease alerts by region and country IDs
            List<DiseaseAlertsTableModel> diseaseAlerts = diseaseAlertsRepository
                    .findByRegionIdOrCountryId(region.getRegionId(), country.getCountryId());

            alertDetails.put("region", region.getRegionName());
            alertDetails.put("country", country.getCountryName());
            alertDetails.put("diseaseAlerts", diseaseAlerts);

            result.add(alertDetails);
        }

        return result;
    }
}
