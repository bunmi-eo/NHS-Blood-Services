drop table if exists users;
drop table if exists country;
drop table if exists regions;
drop table if exists diseases;
drop table if exists disease_symptoms;
drop table if exists country_alerts;
drop table if exists region_alerts;

drop view if exists country_alerts;


CREATE TABLE users (
                       user_ID bigint NOT NULL AUTO_INCREMENT PRIMARY KEY,
                       email text NOT NULL,
                       password text NOT NULL,
                       salt text NOT NULL,
                       name text NOT NULL,
                       nhs_number bigint NOT NULL,
                       is_staff boolean,
                       created TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE INNODB;

CREATE TABLE country (
                         country_ID bigint NOT NULL AUTO_INCREMENT PRIMARY KEY,
                         country_name text
) ENGINE INNODB;

CREATE TABLE regions (
                         region_ID bigint NOT NULL AUTO_INCREMENT PRIMARY KEY,
                         country_ID bigint,
                         FOREIGN KEY (country_ID) REFERENCES country(country_ID),
                         region_name text
) ENGINE INNODB;

CREATE TABLE travel_histories (
                                  travel_history_ID bigint NOT NULL AUTO_INCREMENT PRIMARY KEY,
                                  user_ID bigint,
                                  FOREIGN KEY (user_ID) REFERENCES users(user_ID),
                                  region_ID bigint,
                                  FOREIGN KEY (region_ID) REFERENCES regions(region_ID),
                                  start_date TIMESTAMP,
                                  end_date TIMESTAMP
) ENGINE INNODB;

CREATE TABLE diseases (
                          disease_ID bigint NOT NULL AUTO_INCREMENT PRIMARY KEY,
                          code bigint,
                          name text,
                          description text,
                          created TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE INNODB;

CREATE TABLE disease_symptoms (
                                  disease_symptom_ID bigint NOT NULL AUTO_INCREMENT PRIMARY KEY,
                                  disease_ID bigint,
                                  FOREIGN KEY (disease_ID) REFERENCES diseases(disease_ID),
                                  symptom text
) ENGINE INNODB;

CREATE TABLE country_alerts(
                               country_alert_ID bigint NOT NULL AUTO_INCREMENT PRIMARY KEY,
                               country_ID bigint,
                               FOREIGN KEY (country_ID) REFERENCES country(country_ID),
                               disease_ID bigint,
                               FOREIGN KEY (disease_ID) REFERENCES diseases(disease_ID),
                               alert_level integer,
                               created TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE INNODB;

CREATE TABLE region_alerts(
                              region_alert_ID bigint NOT NULL AUTO_INCREMENT PRIMARY KEY,
                              region_ID bigint REFERENCES regions(region_ID),
                              FOREIGN KEY (region_ID) REFERENCES regions(region_ID),
                              disease_ID bigint REFERENCES diseases(disease_ID),
                              FOREIGN KEY (disease_ID) REFERENCES diseases(disease_ID),
                              alert_level integer,
                              created TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE INNODB;

CREATE TABLE alerts (
                        id BIGINT AUTO_INCREMENT PRIMARY KEY,
                        alert_name VARCHAR(255),
                        severity_level VARCHAR(50),
                        selection_type VARCHAR(50),
                        selected_location VARCHAR(255),
                        staff_notification_message TEXT,
                        effective_start_date VARCHAR(50),
                        effective_end_date VARCHAR(50)
) ENGINE INNODB;