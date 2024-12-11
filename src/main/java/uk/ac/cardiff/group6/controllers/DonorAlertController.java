package uk.ac.cardiff.group6.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import org.springframework.http.ResponseEntity;

import uk.ac.cardiff.group6.logic.DonorAlertService;
import uk.ac.cardiff.group6.logic.TravelResultsService;
import uk.ac.cardiff.group6.models.datamodel.TravelResultsTableModel;
import uk.ac.cardiff.group6.models.datamodel.UsersTableModel;

import java.util.Map;
import java.util.Optional;

@Controller
@RequestMapping("/DonorAlerts")
public class DonorAlertController {

    private final DonorAlertService donorAlertService;
    private final TravelResultsService travelResultsService;

    /**
     * Constructor for the donor alert controller
     *
     * @param donorAlertService The donor alert service
     * @param travelResultsService The travel results service
     */
    public DonorAlertController(DonorAlertService donorAlertService, TravelResultsService travelResultsService) {
        this.donorAlertService = donorAlertService;
        this.travelResultsService = travelResultsService;
    }

    /**
     * Method to get the donor alerts for a user
     *
     * @param userId    The user ID
     * @param sortOrder The sort order
     * @param model     The model
     * @return The donor alerts page
     */
    @GetMapping("/{userId}")
    public String getDonorAlerts(@PathVariable Integer userId,
                                 @RequestParam(value = "sort", defaultValue = "asc") String sortOrder,
                                 Model model) {
        Map<String, Object> result = donorAlertService.getDonorAlertsWithFlags(userId, sortOrder);
        model.addAllAttributes(result);
        return "donor-alerts";
    }

    /**
     * Method to save a travel result for a user
     *
     * @param userId      The user ID
     * @param travelResult The travel result to save
     * @return The saved travel result
     */
    @PostMapping("/{userId}/saveTravelResult")
    public ResponseEntity<TravelResultsTableModel> saveTravelResult(@PathVariable Integer userId,
                                                                    @RequestBody TravelResultsTableModel travelResult) {
        // Create a new UsersTableModel and set the userId
        UsersTableModel user = new UsersTableModel();
        user.setUserId(userId);  // Manually setting the userId

        // Set the user in the travel result
        travelResult.setUser(user);

        // Save the travel result using TravelResultsService
        TravelResultsTableModel savedResult = travelResultsService.saveTravelResult(travelResult);

        // Return the saved result as a response
        return ResponseEntity.ok(savedResult);
    }
    /**
     * Method to get the current travel result for a user
     *
     * @param userId The user ID
     * @return The current travel result
     */
    @GetMapping("/{userId}/currentTravelResult")
    public ResponseEntity<TravelResultsTableModel> getCurrentTravelResult(@PathVariable Integer userId) {
        Optional<TravelResultsTableModel> travelResult = travelResultsService.getCurrentTravelResult(userId);
        return travelResult
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

}
