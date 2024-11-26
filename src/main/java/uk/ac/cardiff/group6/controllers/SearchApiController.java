package uk.ac.cardiff.group6.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;
import uk.ac.cardiff.group6.models.datamodel.SearchTableModel;
import uk.ac.cardiff.group6.logic.SearchService;

import java.util.List;

@Controller
public class SearchApiController {

    @Autowired
    private SearchService searchService;

    @GetMapping("/search")
    public String searchPage() {
        return "SearchPageTh";
    }

    @GetMapping("/api/searchTableModel/search/{query}")
    @ResponseBody
    public List<SearchTableModel> search(@PathVariable String query) {
        return searchService.searchByName(query);
    }
}