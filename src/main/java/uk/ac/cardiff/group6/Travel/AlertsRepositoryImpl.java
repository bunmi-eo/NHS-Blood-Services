package uk.ac.cardiff.group6.Travel;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AlertsRepositoryImpl implements AlertsRepository {
    private JdbcTemplate jdbcTemplate;
    private RowMapper<Alerts> alertsMapper;
    private RowMapper<AlertsLine> alertsLineMapper;
    private RowMapper<AlertsLineSummary> alertsLineSummaryMapper;

    public AlertsRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        setAlertsMapper();
        /* setAlertsLineMapper();*/
        setAlertsLineSummaryMapper();

    }

    private void setAlertsLineSummaryMapper() {
    }


    private void setAlertsMapper() {
        alertsMapper = (rs, i) -> new Alerts(
                rs.getLong("id"),
                rs.getString("alertsName"),
                rs.getString("severityLevel"),
                rs.getString("selectionType"),
                rs.getString("selectedLocation"),
                rs.getString("staffNotificationMessage"),
                rs.getString("effectiveStartDate"),
                rs.getString("effectiveEndDate")
        );
    }
}


    /**
    private void setAlertsLineSummaryMapper() {
        alertsLineSummaryMapper = (rs, i) -> new AlertsLineSummary(
                rs.getLong("id"),
                rs.getString("alert_name"),
                rs.getString("severity_level"),
                rs.getString("selection_type"),
                rs.getString("selected_location"),
                rs.getString("staff_notification_message"),
                rs.getString("effective_start_date"),
                rs.getString("effective_end_date")
        );
    }
    private void setAlertsLineSummaryMapper() {
        alertsLineSummaryMapper = (rs, i) -> new AlertsLineSummary(
                rs.getLong("id"),
                rs.getString("alert_name"),
                rs.getString("severity_level"),
                rs.getString("selection_type"),
                rs.getString("selected_location"),
                rs.getString("staff_notification_message"),
                rs.getString("effective_start_date"),
                rs.getString("effective_end_date")
        );
    }

}

     */



/**
public AlertsRepositoryImpl(JdbcTemplate aJdbc) {


    this.jdbc = aJdbc;

    setAlertsMapper();

}
    private void setAlertsMapper () {

        alertsMapper = (rs, i) -> new Alerts()


    }
        rs.id = id;
        rs.alertName = alertName;
        rs.severityLevel = severityLevel;
        rs.selectionType = selectionType;
        rs.selectedLocation = selectedLocation;
        rs.staffNotificationMessage = staffNotificationMessage;
        rs.effectiveStartDate = effectiveStartDate;
        rs.effectiveEndDate = effectiveEndDate;
    } */






