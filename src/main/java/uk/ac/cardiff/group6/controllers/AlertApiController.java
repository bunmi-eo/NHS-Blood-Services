package uk.ac.cardiff.group6.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.;
import uk.ac.cardiff.group6.logic.AlertService;
import uk.ac.cardiff.group6.models.form.AlertForm;

@RestController
@RequestMapping("/api/alert/add/form")
public class AlertApiController {
    private final AlertService alertService;


    @Autowired
    public AlertApiController(AlertService alertService) {
        this.alertService = alertService;
    }

    @PostMapping("/addAlert")
    public static void saveAlert(@RequestBody AlertForm body) {
       AlertService.saveAlert(body);
    }
}
