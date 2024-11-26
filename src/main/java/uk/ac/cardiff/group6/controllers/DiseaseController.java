package uk.ac.cardiff.group6.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DiseaseController {

    @GetMapping("/Disease/Form")
    public String addDisease(){
        return "AddNewDisease";
    }
}
