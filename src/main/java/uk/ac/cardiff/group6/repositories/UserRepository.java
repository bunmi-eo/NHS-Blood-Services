package uk.ac.cardiff.group6.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import uk.ac.cardiff.group6.models.datamodel.UsersTableModel;

import java.util.List;

@Repository
public interface UserRepository  extends JpaRepository<UsersTableModel, Integer> {
    @Query("SELECT u FROM UsersTableModel u WHERE u.name LIKE %?1%")
    List<UsersTableModel> searchUsersByName(String name);

    UsersTableModel findByUserId(Integer userId);

    // Custom query to check if email exists
    boolean existsByEmail(String email);

    // Custom query to check if NHS number exists
    boolean existsByNhsNumber(long nhsNumber);
}
