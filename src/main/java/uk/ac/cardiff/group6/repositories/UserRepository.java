package uk.ac.cardiff.group6.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import uk.ac.cardiff.group6.models.datamodel.UsersTableModel;

import java.util.List;

/**
 * User data repository.
 */
@Repository
public interface UserRepository  extends JpaRepository<UsersTableModel, Integer> {
    @Query("SELECT u FROM UsersTableModel u WHERE u.name LIKE %?1%")
    List<UsersTableModel> searchUsersByName(String name);

    @Query("SELECT DISTINCT u FROM UsersTableModel u WHERE u.name LIKE %:query%")
    List<UsersTableModel> searchByName(@Param("query") String query);

    UsersTableModel findByUserId(Integer userId);

    /*
     * Custom query to find user with their email
    */
    UsersTableModel findByEmail(String email);

    // Custom query to check if email exists
    boolean existsByEmail(String email);

    // Custom query to check if NHS number exists
    boolean existsByNhsNumber(long nhsNumber);
}
