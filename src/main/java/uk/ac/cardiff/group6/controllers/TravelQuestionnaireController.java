package uk.ac.cardiff.group6.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TravelQuestionnaireController {
    @GetMapping("/screening/questionnaire/travel")
    public String getQuestionnaire() {
        return "TravelQuestionnaire";
    }

    @GetMapping("/screening/users/search")
    public String getUserSearchPage() {
        return "StaffUserSearch";  // Name of the HTML file
    }
}
