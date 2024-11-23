package uk.ac.cardiff.group6.models.form;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.lang.Nullable;

import java.util.List;

@Data
@AllArgsConstructor
public class TravelQuestionnaireForm {
    private List<TravelArea> data;

    @Data
    @AllArgsConstructor
    public class TravelArea {
        private Integer countryId;
        private Integer regionId;
        private java.sql.Date startDate;
        private java.sql.Date endDate;
    }
}
