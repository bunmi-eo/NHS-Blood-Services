package uk.ac.cardiff.group6.logic;

import uk.ac.cardiff.group6.models.datamodel.TravelResultsTableModel;
import uk.ac.cardiff.group6.repositories.TravelResultsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TravelResultsService {

    private final TravelResultsRepository travelResultsRepository;

    // Constructor injection for the repository
    @Autowired
    public TravelResultsService(TravelResultsRepository travelResultsRepository) {
        this.travelResultsRepository = travelResultsRepository;
    }

    // Method to save a TravelResult
    public TravelResultsTableModel saveTravelResult(TravelResultsTableModel travelResult) {
        return travelResultsRepository.save(travelResult);
    }
}
