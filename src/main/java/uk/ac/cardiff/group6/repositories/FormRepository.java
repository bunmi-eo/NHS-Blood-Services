package uk.ac.cardiff.group6.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import uk.ac.cardiff.group6.models.datamodel.TravelHistoryTableModel;

import java.time.LocalDate;

@Repository
public interface FormRepository extends JpaRepository<TravelHistoryTableModel, Integer> {

    @Query("SELECT MAX(t.endDate) FROM TravelHistoryTableModel t WHERE t.user.userId = :userId")
    LocalDate findLastTravelDateByUserId(Integer userId);
}