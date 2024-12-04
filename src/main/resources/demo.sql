/* File contains dummy data for demo purposes */

/* Insert countries */
INSERT INTO country (country_name) VALUES ('United States');
INSERT INTO country (country_name) VALUES ('Canada');
INSERT INTO country (country_name) VALUES ('Mexico');
INSERT INTO country (country_name) VALUES ('Brazil');
INSERT INTO country (country_name) VALUES ('Argentina');
INSERT INTO country (country_name) VALUES ('Chile');
INSERT INTO country (country_name) VALUES ('Peru');
INSERT INTO country (country_name) VALUES ('Colombia');
INSERT INTO country (country_name) VALUES ('Venezuela');
INSERT INTO country (country_name) VALUES ('Ecuador');
INSERT INTO country (country_name) VALUES ('Bolivia');
INSERT INTO country (country_name) VALUES ('Paraguay');
INSERT INTO country (country_name) VALUES ('Uruguay');
INSERT INTO country (country_name) VALUES ('Guyana');
INSERT INTO country (country_name) VALUES ('Suriname');
INSERT INTO country (country_name) VALUES ('French Guiana');
INSERT INTO country (country_name) VALUES ('France');
INSERT INTO country (country_name) VALUES ('Spain');
INSERT INTO country (country_name) VALUES ('Portugal');
INSERT INTO country (country_name) VALUES ('Italy');
INSERT INTO country (country_name) VALUES ('Germany');
INSERT INTO country (country_name) VALUES ('United Kingdom');
INSERT INTO country (country_name) VALUES ('Ireland');
INSERT INTO country (country_name) VALUES ('Netherlands');
INSERT INTO country (country_name) VALUES ('Belgium');
INSERT INTO country (country_name) VALUES ('Luxembourg');
INSERT INTO country (country_name) VALUES ('Switzerland');
INSERT INTO country (country_name) VALUES ('Austria');
INSERT INTO country (country_name) VALUES ('Liechtenstein');
INSERT INTO country (country_name) VALUES ('Monaco');
INSERT INTO country (country_name) VALUES ('Andorra');
INSERT INTO country (country_name) VALUES ('San Marino');
INSERT INTO country (country_name) VALUES ('Vatican City');
INSERT INTO country (country_name) VALUES ('Malta');
INSERT INTO country (country_name) VALUES ('Greece');
INSERT INTO country (country_name) VALUES ('Cyprus');
INSERT INTO country (country_name) VALUES ('Turkey');
INSERT INTO country (country_name) VALUES ('Bulgaria');
INSERT INTO country (country_name) VALUES ('Romania');
INSERT INTO country (country_name) VALUES ('Moldova');
INSERT INTO country (country_name) VALUES ('Ukraine');

/* Create diseases */
INSERT INTO diseases (name) VALUES ('Malária');
INSERT INTO diseases (name) VALUES ('West Nile Virus');

/* Create disease alerts */
INSERT INTO disease_alerts (disease_id, country_id, region_id, alert_level, start_date, end_date)
VALUES (2, 41, null, 4, '2023-01-01', null);

/* Create Users */
INSERT INTO users
(user_id, email, is_staff, nhs_number, name, password, salt, created)
VALUES (1, 'testing@cardiff.ac.uk', 0, 123456789, 'John Doe', 'password', 'salt', CURRENT_DATE),
       (2, 'testing2@cardiff.ac.uk', 0, 987654321, 'Jane Doe', 'password', 'salt', CURRENT_DATE);