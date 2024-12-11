package uk.ac.cardiff.group6.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.*;
import uk.ac.cardiff.group6.logic.DiseaseService;
import uk.ac.cardiff.group6.models.datamodel.DiseasesTableModel;
import uk.ac.cardiff.group6.models.form.DiseaseForm;

@RestController
@RequestMapping("/api/disease/form")
public class DiseaseApiController {
    private final DiseaseService diseaseService;

    @Autowired
    public DiseaseApiController(DiseaseService diseaseService) {
        this.diseaseService = diseaseService;
    }

    @PostMapping("/disease/form")
    public void saveDisease(@RequestBody DiseasesTableModel body) {

        diseaseService.save(body);
    }
}
