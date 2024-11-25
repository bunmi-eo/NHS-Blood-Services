package uk.ac.cardiff.group6.Travel;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;
import java.util.Map;


@Data
@AllArgsConstructor

public class AlertsInProgress {
    public String getAlertsName() {

        private String diseaseName;
        private Map<Long, AlertsLineInProgress> alertsLines;

    public AlertsInProgress() {
            diseaseName = "";
            alertsLines = new java.util.HashMap<>();

        }
      /**  public void addItem(MenuItem item) {
            OrderLineInProgress orderLine = orderLines.get(item.getId());
            if (orderLine == null) {
                orderLine = new OrderLineInProgress(item.getId(), item.getName());
                orderLines.put(item.getId(), orderLine);
            } else {
                orderLine.incrementQuantity();
            }
        }
        */


   /** public void getAlertsLines() {
    }
    */

        public List<AlertsLineInProgress> getOrderLines() {
            return List.copyOf(alertsLines.values());
        }

    }
