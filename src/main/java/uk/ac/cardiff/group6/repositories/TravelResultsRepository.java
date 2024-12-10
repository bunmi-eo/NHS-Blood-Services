package uk.ac.cardiff.group6.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import uk.ac.cardiff.group6.models.datamodel.TravelResultsTableModel;

import java.util.Optional;

@Repository
public interface TravelResultsRepository extends JpaRepository<TravelResultsTableModel, Integer> {

    /**
     * Find a travel result by the user ID.
     *
     * @param userId The user ID.
     * @return The travel result.
     */
    @Query("SELECT t FROM TravelResultsTableModel t WHERE t.user.userId = :userId")
    Optional<TravelResultsTableModel> findByUserId(Integer userId);
}
