package uk.ac.cardiff.group6.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import uk.ac.cardiff.group6.logic.HeaderService;

import java.util.List;

@Controller
public class HeaderController {

    @Autowired
    private HeaderService headerService;

    @GetMapping("/other-search")
    public String search(@RequestParam(name = "query", required = false) String query, Model model) {
        if (query == null || query.trim().isEmpty()) {
            model.addAttribute("error", "Please enter a search term.");
            return "headerSearchResults";
        }

        model.addAttribute("query", query);

        // Use the headerService to perform the search
        List<String> results = headerService.search(query);

        if (results.isEmpty()) {
            model.addAttribute("message", "No results found for '" + query + "'.");
        }

        model.addAttribute("results", results);
        return "headerSearchResults";
    }
}
