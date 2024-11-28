package uk.ac.cardiff.group6.repositories;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import uk.ac.cardiff.group6.models.datamodel.UsersTableModel;

import java.sql.Date;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class UserRepositoryTests {

    @Autowired
    private UserRepository userRepository;

    @Test
    public void testSearchByName() {
        // Given
        UsersTableModel user1 = new UsersTableModel(null, "john.doe@example.com", "password1", "salt1", "John Doe", 123456789L, false, Date.valueOf("2023-01-01"));
        UsersTableModel user2 = new UsersTableModel(null, "jane.doe@example.com", "password2", "salt2", "Jane Doe", 987654321L, false, Date.valueOf("2023-01-02"));
        userRepository.save(user1);
        userRepository.save(user2);

        // When
        List<UsersTableModel> result = userRepository.searchByName("Doe");

        // Then
        assertThat(result).hasSize(2).extracting(UsersTableModel::getName).containsExactlyInAnyOrder("John Doe", "Jane Doe");
    }
}