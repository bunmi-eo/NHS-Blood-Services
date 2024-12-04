package uk.ac.cardiff.group6.logic;

import lombok.AllArgsConstructor;
import lombok.Data;



@Data
@AllArgsConstructor
public class Alert {

    private int id;
    private String alertName;
    private String selectionType;
    private String countryId;
    private String regionId;
    private int startDate;
    private int endDate;
    private String message;

    public Alert(int id, String alertName, String selectionType, String countryId, String regionId, String message, int startDate, int endDate) {
        this(0,"", "", "", "",0,0,"" );
    }

    public boolean isNew() {
        return this.id == 0;
    }

}
