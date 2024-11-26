package uk.ac.cardiff.group6.logic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uk.ac.cardiff.group6.models.datamodel.SearchTableModel;
import uk.ac.cardiff.group6.repositories.SearchRepository;

import java.util.List;

@Service
public class SearchService {

    @Autowired
    private SearchRepository searchRepository;

    public List<SearchTableModel> searchByName(String query) {
        System.out.println("Search query: " + query);
        return searchRepository.searchByName(query);
    }
}