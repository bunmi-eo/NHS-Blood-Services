package uk.ac.cardiff.group6.controllers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.*;
import uk.ac.cardiff.group6.logic.AlertService;
import uk.ac.cardiff.group6.models.form.AlertForm;

@RestController
@RequestMapping("/api/alert/form")
public class AlertApiController {
    private static AlertService alertService = null;


    @Autowired
    public AlertApiController(AlertService alertService) {
        this.alertService = alertService;
    }
    @PostMapping("/api/alert/form")
    public static void saveAlert(@RequestBody AlertForm body) {
       alertService.save(body);
    }
}
