package uk.ac.cardiff.group6.logic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uk.ac.cardiff.group6.models.form.UserForm;
import uk.ac.cardiff.group6.models.datamodel.UsersTableModel;
import uk.ac.cardiff.group6.repositories.UserRepository;
import org.springframework.dao.DataIntegrityViolationException;

@Service
public class UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void addUser(UserForm userForm) {
        // Check if the email already exists
        if (userRepository.existsByEmail(userForm.getEmail())) {
            throw new IllegalArgumentException("Email already exists.");
        }

        // Check if the NHS number already exists
        if (userRepository.existsByNhsNumber(userForm.getNhsNumber())) {
            throw new IllegalArgumentException("NHS Number already exists.");
        }

        UsersTableModel newUser = new UsersTableModel();
        newUser.setName(userForm.getName());
        newUser.setEmail(userForm.getEmail());
        newUser.setNhsNumber(userForm.getNhsNumber());
        newUser.setStaff(false);
        newUser.setCreated(new java.sql.Date(System.currentTimeMillis()));
        newUser.setPassword(null);
        newUser.setSalt(null);

        userRepository.save(newUser);
    }
}
