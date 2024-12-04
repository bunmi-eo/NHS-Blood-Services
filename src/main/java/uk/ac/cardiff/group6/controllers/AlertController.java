package uk.ac.cardiff.group6.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.AbstractBindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import uk.ac.cardiff.group6.logic.AlertService;
import uk.ac.cardiff.group6.models.form.AlertForm;
import uk.ac.cardiff.group6.models.form.TravelQuestionnaireForm;
import uk.ac.cardiff.group6.repositories.AlertRepository;
import uk.ac.cardiff.group6.models.datamodel.DiseasesTableModel;

;
import uk.ac.cardiff.group6.models.datamodel.DiseaseAlertsTableModel;
import uk.ac.cardiff.group6.repositories.AlertRepository;
import uk.ac.cardiff.group6.logic.Alert;

@Controller
public class AlertController {

    private final AlertRepository alertRepository;
    private final AlertService alertService;

    public AlertController(AlertRepository alertRepository, AlertService alertService) {

        this.alertRepository = alertRepository;
        this.alertService = alertService;
    }

    @PostMapping("/submit/alert/form")
    public void saveAlertForm(@RequestBody AlertForm alertBody) {
        alertService.saveAlertForm(alertBody);
    }


    @GetMapping("/alert/form")
    public ModelAndView getAlertForm() {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.addObject("alertForm", new AlertForm());
        return modelAndView;
    }


    @PostMapping("/alert/form")
    public ModelAndView submitForm(Alert alertForm){
        // Check for duplicate disease name or SNOMED CT ID
        String x = alertForm.getAlertName();
        if (x != null) {
            bindingResult.rejectValue("alertName", "error.name", "An Alert with this name already exists.");
        }

//        if (alertService.toString(alertForm.getAlertName())) {
//            bindingResult.rejectValue("alertName", "error.name", "An Alert with this name already exists.");
//        }


     if (bindingResult.hasErrors()) {
        bindingResult.getAllErrors().forEach(System.out.println());
        System.out.println("Validation errors detected. Returning to form.");
//        return alertForm;
    }

        alertRepository.saveAlert(alert);
        return new ModelAndView("redirect:/alert/form");
}

    System.out.println("Saving alert: " + alertForm);

DiseaseAlertsTableModel diseaseAlertsEntity = this.getDiseaseAlertsTableModel(alertForm);
        alertService.save(diseaseAlertsEntity);
        System.out.println("Alert saved successfully.");
        return "redirect:/alert/form";
                }


private  DiseaseAlertsTableModel getDiseaseAlertsTableModel(AlertForm alertForm) {
    DiseaseAlertsTableModel diseaseAlertsEntity = new DiseaseAlertsTableModel();
    diseaseAlertsEntity.setId(alertForm.getId());
    return diseaseAlertsEntity;



}
