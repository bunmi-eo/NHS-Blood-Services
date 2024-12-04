package uk.ac.cardiff.group6.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import uk.ac.cardiff.group6.models.datamodel.UsersTableModel;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<UsersTableModel, Integer> {
    @Query("SELECT DISTINCT u FROM UsersTableModel u WHERE u.name LIKE %:query%")
    List<UsersTableModel> searchByName(@Param("query") String query);
}