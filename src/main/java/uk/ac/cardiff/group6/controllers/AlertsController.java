package uk.ac.cardiff.group6.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class AlertsController {

    //mappings for the alerts form
    @GetMapping("/alertsform")
    public ModelAndView getAlertsForm() {
        ModelAndView modelAndView = new ModelAndView("/alertsForm");
        return modelAndView;
    }

    @PostMapping("/alertsform")
    public ModelAndView submitAlert() {
        // You'll want to add logic here to handle the form data
        ModelAndView modelAndView = new ModelAndView("redirect:/");
        return modelAndView;
    }
}


