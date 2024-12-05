package uk.ac.cardiff.group6.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import uk.ac.cardiff.group6.logic.FormService;

@Controller
public class DashboardApiController {

    @Autowired
    private FormService formService;

    @GetMapping("/dashboard")
    public String getDashboard(Model model) {
        model.addAttribute("lastFilledTravelHistory", formService.getLastTravelDateByUserId());
        return "dashboard";
    }

    @GetMapping("/api/forms/findLastFilledTravelHistory")
    public String getLastFilledTravelHistory() {
        return formService.getLastTravelDateByUserId();
    }

    @GetMapping("/travelHistory")
    public String getTravelHistory(Model model) {
        return "travelHistory";
    }
}