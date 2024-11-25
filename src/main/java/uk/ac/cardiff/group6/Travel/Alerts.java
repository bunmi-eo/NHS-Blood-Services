package uk.ac.cardiff.group6.Travel;
import com.fasterxml.jackson.databind.util.EnumValues;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class Alerts {
    /**
     * Primary key and unique identifier for the order over time.
     * This is not used by the customer.
     */
    private Long id;
    private String alertsName;
    /**
     * The order number is a unique identifier for the order on a day.
     * Alerts start from 1 on each day.
     * Alerts can't be placed for the following day.
     */
    private Long alertsNumber;
    private LocalDateTime alertsDate;
    private LocalDateTime submissionTime;

    private Map<Long, AlertsLine> AlertsLines;

    public <AlertsLineInProgress> Alerts(AlertsInProgress alertsInProgress) {

        //these will be set after the Alert is saved.
        id = null;
        alertsNumber = 0L;

        alertsName = alertsInProgress.getAlertsName();

        this.alertsDate = LocalDateTime.now();
        this.submissionTime = null;
        AlertsLines = new HashMap<>();

        for AlertsLineInProgress AlertsLineInProgress; alertsInProgress.getAlertsLines()); {
            AlertsLines.put(AlertsLineInProgress.getAlertsId(), new AlertsLine(id));
        }
    }

    public Alerts(long id, String alertName, String severityLevel, String selectionType, String selectedLocation, String staffNotificationMessage, String effectiveStartDate, String effectiveEndDate) {
    }

    public List<AlertsLine> getOrderLines() {
        EnumValues alertLines = null;
        return List.copyOf((Collection<? extends AlertsLine>) alertLines.values());
    }

    public Boolean isComplete() {
        return submissionTime != null;

    }
}

