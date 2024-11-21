package uk.ac.cardiff.group6.Controllers;

import uk.ac.cardiff.group6.Repository.SearchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class SearchController {

    @Autowired
    private SearchRepository searchRepository;

    @GetMapping("/search")
    public List<String> searchDonors(@RequestParam("name") String name) {
        return searchRepository.searchUsers(name);
    }

    @GetMapping("/searchPage")
    public String getSearchPage(Model model) {
        List<String> users = searchRepository.findAllUsers();
        model.addAttribute("users", users);
        return "SearchTh";
    }
}