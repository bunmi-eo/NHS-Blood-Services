package uk.ac.cardiff.group6.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uk.ac.cardiff.group6.models.datamodel.UsersTableModel;

/**
 * User data repository.
 */
@Repository
public interface UserRepository  extends JpaRepository<UsersTableModel, Integer> {
}
