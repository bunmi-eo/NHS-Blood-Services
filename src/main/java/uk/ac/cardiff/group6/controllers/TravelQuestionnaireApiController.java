package uk.ac.cardiff.group6.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import uk.ac.cardiff.group6.logic.TravelQuestionnaireService;
import uk.ac.cardiff.group6.models.form.TravelQuestionnaireForm;
import java.util.List;

@RestController
@RequestMapping("/api/questionnaire")
public class TravelQuestionnaireApiController {
    private final TravelQuestionnaireService travelQuestionnaireService;

    @Autowired
    public TravelQuestionnaireApiController(TravelQuestionnaireService travelQuestionnaireService) {
        this.travelQuestionnaireService = travelQuestionnaireService;
    }

    @PostMapping("/travel")
    public void saveTravelHistory(@RequestBody TravelQuestionnaireForm body) {
        travelQuestionnaireService.saveTravelHistory(body, null);
    }
}
