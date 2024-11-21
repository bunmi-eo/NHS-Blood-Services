-- Insert dummy data into users table
INSERT INTO users (email, password, salt, name, nhs_number, is_staff) VALUES
                                                                          ('john.doe@example.com', 'password123', 'salt123', 'John Doe', 1234567890, false),
                                                                          ('jane.smith@example.com', 'password456', 'salt456', 'Jane Smith', 9876543210, true);

-- Insert dummy data into country table
INSERT INTO country (country_name) VALUES
                                       ('United Kingdom'),
                                       ('United States');

-- Insert dummy data into regions table
INSERT INTO regions (country_ID, region_name) VALUES
                                                  (1, 'England'),
                                                  (1, 'Scotland'),
                                                  (2, 'California'),
                                                  (2, 'Texas');

-- Insert dummy data into travel_histories table
INSERT INTO travel_histories (user_ID, region_ID, start_date, end_date) VALUES
                                                                            (1, 1, '2023-01-01 00:00:00', '2023-01-10 00:00:00'),
                                                                            (2, 3, '2023-02-01 00:00:00', '2023-02-15 00:00:00');

-- Insert dummy data into diseases table
INSERT INTO diseases (code, name, description) VALUES
                                                   (1001, 'Flu', 'Influenza, commonly known as the flu, is an infectious disease caused by an influenza virus.'),
                                                   (1002, 'COVID-19', 'Coronavirus disease 2019 (COVID-19) is a contagious disease caused by severe acute respiratory syndrome coronavirus 2 (SARS-CoV-2).');

-- Insert dummy data into disease_symptoms table
INSERT INTO disease_symptoms (disease_ID, symptom) VALUES
                                                       (1, 'Fever'),
                                                       (1, 'Cough'),
                                                       (2, 'Shortness of breath'),
                                                       (2, 'Loss of taste or smell');

-- Insert dummy data into country_alerts table
INSERT INTO country_alerts (country_ID, disease_ID, alert_level) VALUES
                                                                     (1, 1, 2),
                                                                     (2, 2, 3);

-- Insert dummy data into region_alerts table
INSERT INTO region_alerts (region_ID, disease_ID, alert_level) VALUES
                                                                   (1, 1, 1),
                                                                   (3, 2, 2);
-- Insert dummy data into users table
INSERT INTO users (email, password, salt, name, nhs_number, is_staff) VALUES
                                                                          ('john.doe@example.com', 'password123', 'salt123', 'John Doe', 1234567890, false),
                                                                          ('jane.smith@example.com', 'password456', 'salt456', 'Jane Smith', 9876543210, true);

-- Insert dummy data into country table
INSERT INTO country (country_name) VALUES
                                       ('United Kingdom'),
                                       ('United States');

-- Insert dummy data into regions table
INSERT INTO regions (country_ID, region_name) VALUES
                                                  (1, 'England'),
                                                  (1, 'Scotland'),
                                                  (2, 'California'),
                                                  (2, 'Texas');

-- Insert dummy data into travel_histories table
INSERT INTO travel_histories (user_ID, region_ID, start_date, end_date) VALUES
                                                                            (1, 1, '2023-01-01 00:00:00', '2023-01-10 00:00:00'),
                                                                            (2, 3, '2023-02-01 00:00:00', '2023-02-15 00:00:00');

-- Insert dummy data into diseases table
INSERT INTO diseases (code, name, description) VALUES
                                                   (1001, 'Flu', 'Influenza, commonly known as the flu, is an infectious disease caused by an influenza virus.'),
                                                   (1002, 'COVID-19', 'Coronavirus disease 2019 (COVID-19) is a contagious disease caused by severe acute respiratory syndrome coronavirus 2 (SARS-CoV-2).');

-- Insert dummy data into disease_symptoms table
INSERT INTO disease_symptoms (disease_ID, symptom) VALUES
                                                       (1, 'Fever'),
                                                       (1, 'Cough'),
                                                       (2, 'Shortness of breath'),
                                                       (2, 'Loss of taste or smell');

-- Insert dummy data into country_alerts table
INSERT INTO country_alerts (country_ID, disease_ID, alert_level) VALUES
                                                                     (1, 1, 2),
                                                                     (2, 2, 3);

-- Insert dummy data into region_alerts table
INSERT INTO region_alerts (region_ID, disease_ID, alert_level) VALUES
                                                                   (1, 1, 1),
                                                                   (3, 2, 2);
