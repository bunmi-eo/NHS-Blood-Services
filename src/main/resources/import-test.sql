/* Create a test user */
INSERT INTO users
(user_id, email, is_staff, name, nhs_number, password, salt, created)
VALUES (1, 'testing@cardiff.ac.uk', 0, 'John Smith', 123456789, null, null, CURRENT_DATE),
       (2, 'janeD@cardiff.wales', 0, 'Jane Doe', 987654321, '$2a$10$n.xD6Lq.K9cLg3XDyoYv6u8FVIOi1R61QZvZxWzdv9d2UrVw3lSdu', 'PGAalri6yPgWRPv18UxDgQ==', CURRENT_DATE);

/* Create test countries */
INSERT INTO country
(country_id, country_name)
VALUES (1, 'Test'), (2, 'Testing');

/* Create test regions */
INSERT INTO regions
(region_id, region_name, country_id)
VALUES (1, 'Test', 1), (2, 'Testing', 2);

/* Create test travel history */
INSERT INTO travel_histories
(travel_history_id, user_id, country_id, region_id, start_date, end_date)
VALUES (1, 1, 1, null, '2024-11-14', '2024-11-22'), (2, 1, null, 2, '2020-01-01', '2020-01-02');

/* Create test disease */
INSERT INTO diseases
(disease_id, name, description)
VALUES (1, 'Test', 'Testing');

/* Create test symptoms */
INSERT INTO disease_symptoms
(disease_symptom_id, disease_id, symptom)
VALUES (1, 1, 'Test'), (2, 1, 'Testing');

/* Create test disease alerts */
INSERT INTO disease_alerts
(disease_alerts_id, alert_level, created, end_date, start_date, country_id, disease_id, region_id)
VALUES (1, 1, CURRENT_DATE, null, '2020-03-15', 1, 1, null), (2, 1, CURRENT_DATE, null, '2020-01-02', null, 1, 2);

INSERT INTO travel_results
(travelresultsid,decision,notes, user_id)
VALUES (1, 2, 'Must have testing due to visiting Egypt', 1)