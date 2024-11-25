package uk.ac.cardiff.group6.Travel;
import java.util.List;

public interface AlertsRepository {

    Alerts save(Alerts alerts);
    Alerts findById(Long id);
    AlertsSummary findSummaryById(Long id);
    List<AlertsSummary> findPendingAlerts();

    }


