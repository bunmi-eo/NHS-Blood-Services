package uk.ac.cardiff.group6.models;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "country_alerts")
public class CountryAlert {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long countryAlertId;

    @ManyToOne
    @JoinColumn(name = "country_ID")
    private Country country;

    @ManyToOne
    @JoinColumn(name = "disease_ID")
    private Disease disease;

    private Integer alertLevel;

    @Column(insertable = false, updatable = false)
    private Timestamp created;
}
