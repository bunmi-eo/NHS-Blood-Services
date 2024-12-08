package uk.ac.cardiff.group6.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controller for the travel questionnaire.
 */
@Controller
public class TravelQuestionnaireController {
    /**
     * Get the travel questionnaire.
     * @return The travel questionnaire.
     */
    @GetMapping("/screening/questionnaire/travel")
    public String getQuestionnaire() {
        return "TravelQuestionnaire";
    }

    @GetMapping("/screening/users/search")
    public String getUserSearchPage() {
        return "StaffUserSearch";  // Name of the HTML file
    }
}
