package uk.ac.cardiff.group6.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

import uk.ac.cardiff.group6.logic.DonorAlertService;

import java.util.List;
import java.util.Map;
import java.util.Comparator;
import java.util.Collections;

@Controller
@RequestMapping("/DonorAlerts")
public class DonorAlertController {

    private final DonorAlertService donorAlertService;

    public DonorAlertController(DonorAlertService donorAlertService) {
        this.donorAlertService = donorAlertService;
    }

    @GetMapping("/{userId}")
    public String getDonorAlerts(@PathVariable Integer userId,
                                 @RequestParam(value = "sort", defaultValue = "asc") String sortOrder,
                                 Model model) {

        List<Map<String, Object>> alerts = donorAlertService.getDonorAlerts(userId);

        // Check if there is no travel history
        boolean noTravelHistory = alerts.isEmpty();

        // Check if any disease alerts were found
        boolean hasDiseaseAlerts = alerts.stream()
                .anyMatch(alert -> !((List<?>) alert.get("diseaseAlerts")).isEmpty());

        // Add flags to the model
        model.addAttribute("noTravelHistory", noTravelHistory);
        model.addAttribute("hasDiseaseAlerts", hasDiseaseAlerts);

        // Sort alerts by country name
        alerts.sort((alert1, alert2) -> {
            String country1 = (String) alert1.get("country");
            String country2 = (String) alert2.get("country");
            return "asc".equals(sortOrder) ? country1.compareTo(country2) : country2.compareTo(country1);
        });

        model.addAttribute("alerts", alerts);
        model.addAttribute("sortOrder", sortOrder);
        System.out.println("DonorAlerts: " + alerts);

        return "donor-alerts";
    }

}
