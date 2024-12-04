package uk.ac.cardiff.group6.Travel;

public interface AlertsCreator {

    AlertsInProgress updateOrder(AlertsInProgress order, Long menuItemId);

    Alerts createAlerts();
}
