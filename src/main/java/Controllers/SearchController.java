package Controllers;

import Repository.SearchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class SearchController {

    @Autowired
    private SearchRepository searchRepository;

    @GetMapping("/search")
    public List<String> searchDonors(@RequestParam("name") String name) {
        return searchRepository.searchUsers(name);
    }
}