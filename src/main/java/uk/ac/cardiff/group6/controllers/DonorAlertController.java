package uk.ac.cardiff.group6.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.ui.Model;

import uk.ac.cardiff.group6.logic.DonorAlertService;

import java.util.List;
import java.util.Map;


@Controller
@RequestMapping("/DonorAlerts")
public class DonorAlertController {

    private final DonorAlertService donorAlertService;

    public DonorAlertController(DonorAlertService donorAlertService) {
        this.donorAlertService = donorAlertService;
    }

    @GetMapping("/{userId}")
    public String getDonorAlerts(@PathVariable Integer userId, Model model) {
        List<Map<String, Object>> alerts = donorAlertService.getDonorAlerts(userId);
        model.addAttribute("alerts", alerts);
        System.out.println("DonorAlerts: " + alerts);
        return "donor-alerts";
    }
}


