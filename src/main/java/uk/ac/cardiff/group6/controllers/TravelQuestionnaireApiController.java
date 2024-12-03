package uk.ac.cardiff.group6.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import uk.ac.cardiff.group6.logic.TravelQuestionnaireService;
import uk.ac.cardiff.group6.models.form.TravelQuestionnaireForm;

/**
 * API controller for the travel questionnaire.
 */
@RestController
@RequestMapping("/api/questionnaire")
public class TravelQuestionnaireApiController {
    private final TravelQuestionnaireService travelQuestionnaireService;

    /**
     * Constructor for the travel questionnaire API controller.
     * @param travelQuestionnaireService The travel questionnaire service.
     */
    @Autowired
    public TravelQuestionnaireApiController(TravelQuestionnaireService travelQuestionnaireService) {
        this.travelQuestionnaireService = travelQuestionnaireService;
    }

    /**
     * Method that facilitates the saving of the travel history to the database.
     * @param body The travel questionnaire form.
     */
    @PostMapping("/travel")
    public void saveTravelHistory(@RequestBody TravelQuestionnaireForm body) {
        travelQuestionnaireService.saveTravelHistory(body, null);
    }
}
