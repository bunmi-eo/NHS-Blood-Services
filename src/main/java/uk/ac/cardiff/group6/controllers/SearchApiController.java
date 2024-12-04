package uk.ac.cardiff.group6.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;
import uk.ac.cardiff.group6.models.datamodel.UsersTableModel;
import uk.ac.cardiff.group6.repositories.UserRepository;
import uk.ac.cardiff.group6.models.web.SearchUserWeb;

import java.util.List;
import java.util.stream.Collectors;

@Controller
public class SearchApiController {
    private final UserRepository userRepository;

    @Autowired
    public SearchApiController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/search")
    public String searchPage() {
        return "SearchPageTh";
    }

    @GetMapping("/api/UsersTableModel/search/{query}")
    @ResponseBody
    public List<SearchUserWeb> searchUsers(@PathVariable String query) {
        List<UsersTableModel> users = userRepository.searchByName(query);
        System.out.println("getting users");
        return users.stream()
                .map(user -> new SearchUserWeb(user.getUserId(), user.getName(), user.getNhsNumber())) // Adjust the mapping as needed
                .collect(Collectors.toList());
    }
}