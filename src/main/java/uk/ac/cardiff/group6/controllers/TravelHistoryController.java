package uk.ac.cardiff.group6.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import uk.ac.cardiff.group6.logic.AlertService;
import uk.ac.cardiff.group6.models.CountryAlert;

import java.util.List;

@Controller
public class TravelHistoryController {

    private final AlertService countryAlertService;

    public TravelHistoryController(AlertService countryAlertService) {
        this.countryAlertService = countryAlertService;
    }

    @GetMapping("/userAlert/{userID}")
    public String getUserAlerts(@PathVariable Long userID, Model model) {
        // Find alerts for the countries the user has visited
        List<CountryAlert> alerts = countryAlertService.getAlertsForUser(userID);

        // Add the alerts to the model for Thymeleaf
        model.addAttribute("alerts", alerts);

        // Return thymeleaf view
        return "userAlerts";
    }
}

