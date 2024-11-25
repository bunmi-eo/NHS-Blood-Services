/* Create a test user */
INSERT INTO users
(user_id, email, is_staff, nhs_number, password, salt, created)
VALUES (1, 'testing@cardiff.ac.uk', 0, 123456789, 'password', 'salt', CURRENT_DATE);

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

/* Create test country alerts */
INSERT INTO country_alerts
(country_alert_id, country_id, disease_id, alert_level, created)
VALUES (1, 1, 1, 1, CURRENT_DATE);

/* Create test region alerts */
INSERT INTO region_alerts
(region_alert_id, region_id, disease_id, alert_level, created)
VALUES (2, 2, 1, 1, CURRENT_DATE);