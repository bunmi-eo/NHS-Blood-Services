package uk.ac.cardiff.group6.logic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uk.ac.cardiff.group6.repositories.UserRepository;
import uk.ac.cardiff.group6.models.datamodel.UsersTableModel;

import java.util.List;

@Service
public class StaffUserSearchService {

    private final UserRepository userRepository;

    @Autowired
    public StaffUserSearchService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UsersTableModel> searchUsersByName(String name) {
        return userRepository.searchUsersByName(name);
    }

    public UsersTableModel getUserById(Integer userId) {
        return userRepository.findByUserId(userId);
    }
}

