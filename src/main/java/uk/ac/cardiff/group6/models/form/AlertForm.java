package uk.ac.cardiff.group6.models.form;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AlertForm {
    private List<Alert> data;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Alert {

        private int alertId, userId, countryId;  //regions are treated as countries
        private String  message;
        private String  alertName;
        private int quarantineDays;
        private boolean quarantine;
        private boolean ongoingAlert;
        private java.sql.Date startDate;
        private java.sql.Date endDate;

    }
}
