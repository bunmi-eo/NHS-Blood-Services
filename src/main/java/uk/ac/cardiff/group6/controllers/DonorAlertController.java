// src/main/java/uk/ac/cardiff/group6/controllers/DonorAlertController.java
package uk.ac.cardiff.group6.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

import uk.ac.cardiff.group6.logic.DonorAlertService;

import java.util.Map;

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

        Map<String, Object> result = donorAlertService.getDonorAlertsWithFlags(userId, sortOrder);

        model.addAllAttributes(result);
        System.out.println("DonorAlerts: " + result.get("alerts"));

        return "donor-alerts";
    }
}