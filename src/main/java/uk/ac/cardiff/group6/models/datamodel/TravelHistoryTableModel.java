package uk.ac.cardiff.group6.models.datamodel;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class TravelHistoryTableModel {
    private long travelHistoryID;
    private long userID;
    private long regionID;
    private LocalDate startDate;
    private LocalDate endDate;
}