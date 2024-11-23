package uk.ac.cardiff.group6;

import uk.ac.cardiff.group6.models.datamodel.UsersTableModel;
import uk.ac.cardiff.group6.repositories.UserRepository;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class DatabaseTestConditions {
    public static void checkUser(UserRepository userRepository) {
        assertDoesNotThrow(() -> {
            if (!userRepository.findById(1).isPresent()) {
                userRepository.save(new UsersTableModel(
                        1,
                        "testing@cardiff.ac.uk",
                        "password",
                        "salt",
                        123456789,
                        false,
                        new java.sql.Date(System.currentTimeMillis())
                ));
            }
        });
    }
}
