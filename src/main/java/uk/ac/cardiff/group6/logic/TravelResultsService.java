package uk.ac.cardiff.group6.logic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uk.ac.cardiff.group6.models.datamodel.TravelResultsTableModel;
import uk.ac.cardiff.group6.repositories.TravelResultsRepository;

import java.util.Optional;

@Service
public class TravelResultsService {

    private final TravelResultsRepository travelResultsRepository;

    @Autowired
    public TravelResultsService(TravelResultsRepository travelResultsRepository) {
        this.travelResultsRepository = travelResultsRepository;
    }

    // Method to save or update a TravelResult
    public TravelResultsTableModel saveTravelResult(TravelResultsTableModel travelResult) {
        Optional<TravelResultsTableModel> existingResult = travelResultsRepository.findByUserId(travelResult.getUser().getUserId());

        // If an existing result is found, update it
        if (existingResult.isPresent()) {
            TravelResultsTableModel resultToUpdate = existingResult.get();
            resultToUpdate.setDecision(travelResult.getDecision());
            resultToUpdate.setNotes(travelResult.getNotes());
            return travelResultsRepository.save(resultToUpdate);
        } else {
            // Otherwise, create a new travel result
            return travelResultsRepository.save(travelResult);
        }
    }

    public Optional<TravelResultsTableModel> getCurrentTravelResult(Integer userId) {
        return travelResultsRepository.findByUserId(userId);
    }

}
