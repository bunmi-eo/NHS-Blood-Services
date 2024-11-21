package uk.ac.cardiff.group6.Services;

import uk.ac.cardiff.group6.Repository.SearchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SearchService {

    @Autowired
    private SearchRepository searchRepository;

    public List<String> searchDonors(String name) {
        return searchRepository.searchUsers(name);
    }
}