package uk.ac.cardiff.group6.logic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import uk.ac.cardiff.group6.models.datamodel.CountryTableModel;
import uk.ac.cardiff.group6.models.datamodel.RegionsTableModel;
import uk.ac.cardiff.group6.models.datamodel.TravelHistoryTableModel;
import uk.ac.cardiff.group6.models.datamodel.UsersTableModel;
import uk.ac.cardiff.group6.models.form.TravelQuestionnaireForm;
import uk.ac.cardiff.group6.repositories.CountryRepository;
import uk.ac.cardiff.group6.repositories.RegionsRepository;
import uk.ac.cardiff.group6.repositories.TravelHistoryRepository;
import uk.ac.cardiff.group6.repositories.UserRepository;

/**
 * Service for the travel questionnaire.
 */
@Service
public class TravelQuestionnaireService {
    private final TravelHistoryRepository travelHistoryRepository;
    private final CountryRepository countryRepository;
    private final RegionsRepository regionsRepository;
    private final UserRepository userRepository;

    /**
     * Constructor for the travel questionnaire service.
     * @param travelHistoryRepository The travel history repository.
     * @param countryRepository The country repository.
     * @param regionsRepository The regions repository.
     * @param userRepository The user repository.
     */
    @Autowired
    public TravelQuestionnaireService(
            TravelHistoryRepository travelHistoryRepository,
            CountryRepository countryRepository,
            RegionsRepository regionsRepository,
            UserRepository userRepository
    ) {
        this.travelHistoryRepository = travelHistoryRepository;
        this.countryRepository = countryRepository;
        this.regionsRepository = regionsRepository;
        this.userRepository = userRepository;
    }

    /**
     * Save the travel history to the database.
     * @param body The travel questionnaire form.
     * @param userId The user ID.
     */
    public void saveTravelHistory(TravelQuestionnaireForm body, Integer userId) {
        // If the user ID is null, set it to a default value
        if (userId == null) {
            userId = 1;
        }

        // Get the object for the user
        var userResponse = userRepository.findById(userId);
        UsersTableModel user = userResponse.orElseThrow(() -> new RuntimeException("User not found"));

        // Loop through the questionnaire data and save it individually database
        body.getData().forEach(data -> {
            // Check if the object already exists in the database
            if (travelHistoryRepository.checkIfExists(data) == 0) {
                // Check if the country entered is null
                CountryTableModel country = null;
                if (data.getCountryId() != null) {
                    // Get the object for the country
                    var countryResponse = countryRepository.findById(data.getCountryId());
                    country = countryResponse.orElseThrow(() -> new RuntimeException("Country not found"));
                }

                // Check if the region entered is null
                RegionsTableModel region = null;
                if (data.getRegionId() != null) {
                    // Get the object for the region
                    var regionsResponse = regionsRepository.findById(data.getRegionId());
                    region = regionsResponse.orElseThrow(() -> new RuntimeException("Region not found"));
                }

                // Save the object to the database as it does not exist
                travelHistoryRepository.save(new TravelHistoryTableModel(
                        0,
                        user,
                        country,
                        region,
                        data.getStartDate(),
                        data.getEndDate()
                ));
            }
            // If the object exists it will not be saved
        });
    }
}
