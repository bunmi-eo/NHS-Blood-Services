package uk.ac.cardiff.group6.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uk.ac.cardiff.group6.logic.TravelQuestionnaireService;
import uk.ac.cardiff.group6.models.form.TravelQuestionnaireForm;



@RestController
@RequestMapping("/api/travelQuestionnaire")
public class StaffTravelApiController {

    private final TravelQuestionnaireService travelQuestionnaireService;

    @Autowired
    public StaffTravelApiController(TravelQuestionnaireService travelQuestionnaireService) {
        this.travelQuestionnaireService = travelQuestionnaireService;
    }

    @PostMapping("/{userId}")
    public ResponseEntity<?> saveTravelHistory(@PathVariable Integer userId, @RequestBody TravelQuestionnaireForm travelQuestionnaireForm) {
        try {
            travelQuestionnaireService.saveTravelHistory(travelQuestionnaireForm, userId);
            return ResponseEntity.ok("Travel questionnaire submitted successfully.");
        } catch (RuntimeException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An unexpected error occurred.");
        }
    }
}

