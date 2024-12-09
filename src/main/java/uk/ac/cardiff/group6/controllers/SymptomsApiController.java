package uk.ac.cardiff.group6.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.*;
import uk.ac.cardiff.group6.logic.SymptomsService;
import uk.ac.cardiff.group6.models.datamodel.DiseaseSymptomsTableModel;

@RestController
@RequestMapping("/api/symptoms/form")
public class SymptomsApiController {
    private final SymptomsService symptomsService;

    @Autowired
    public SymptomsApiController(SymptomsService symptomsService) {
        this.symptomsService = symptomsService;
    }

    @PostMapping("/symptoms/form")
    public void saveDisease(@RequestBody DiseaseSymptomsTableModel body) {

        symptomsService.save(body);
    }
}
