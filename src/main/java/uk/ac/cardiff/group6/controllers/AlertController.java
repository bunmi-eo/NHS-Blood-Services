package uk.ac.cardiff.group6.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AlertController {
    @GetMapping("/home/alert/form")
    public String getQuestionnaire() {
        return "alerts";
    }
}
