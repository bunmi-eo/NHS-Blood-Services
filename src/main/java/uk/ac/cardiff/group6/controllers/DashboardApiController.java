package uk.ac.cardiff.group6.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import uk.ac.cardiff.group6.logic.FormService;
import uk.ac.cardiff.group6.models.datamodel.UsersTableModel;

@Controller
public class DashboardApiController {

    @Autowired
    private FormService formService;

    @GetMapping("/dashboard")
    public String getDashboard(Model model) {
        UsersTableModel firstUser = formService.getFirstUser();
        if (firstUser == null) {
            model.addAttribute("firstUser", new UsersTableModel()); // or handle appropriately
        } else {
            model.addAttribute("firstUser", firstUser);
        }

        String lastFilledTravelHistory = formService.getLastTravelDateByUserId();
        if (lastFilledTravelHistory == null) {
            model.addAttribute("lastFilledTravelHistory", "No travel history found");
        } else {
            model.addAttribute("lastFilledTravelHistory", lastFilledTravelHistory);
        }

        return "dashboardTh";
    }

    @GetMapping("/api/forms/findLastFilledTravelHistory")
    public String getLastFilledTravelHistory() {
        return formService.getLastTravelDateByUserId();
    }

    @GetMapping("/travelHistory")
    public String getTravelHistory(Model model) {
        return "travelHistory";
    }

    @GetMapping("/travelquestionaire")
    public String getTravelQuestionnaire(Model model) {
        return "TravelQuestionnaire";
    }
}