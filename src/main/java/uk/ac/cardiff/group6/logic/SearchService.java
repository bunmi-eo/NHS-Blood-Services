package uk.ac.cardiff.group6.logic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uk.ac.cardiff.group6.models.datamodel.UsersTableModel;
import uk.ac.cardiff.group6.repositories.UserRepository;

import java.util.List;

@Service
public class SearchService {
    private final UserRepository userRepository;

    @Autowired
    public SearchService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UsersTableModel> searchByName(String query) {
        return userRepository.searchByName(query);
    }
}