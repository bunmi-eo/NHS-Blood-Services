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

/* Insert regions for France */
INSERT INTO regions (region_name, country_id) VALUES ('Alpes-Maritimes', 17);
INSERT INTO regions (region_name, country_id) VALUES ('Bouches-du-Rhône', 17);
INSERT INTO regions (region_name, country_id) VALUES ('Gard', 17);
INSERT INTO regions (region_name, country_id) VALUES ('Haute-Garonne', 17);
INSERT INTO regions (region_name, country_id) VALUES ('Hautes-Pyrénées', 17);
INSERT INTO regions (region_name, country_id) VALUES ('Hérault', 17);
INSERT INTO regions (region_name, country_id) VALUES ('Pyrénées-Orientales', 17);
INSERT INTO regions (region_name, country_id) VALUES ('Var', 17);
INSERT INTO regions (region_name, country_id) VALUES ('Vaucluse', 17);
INSERT INTO regions (region_name, country_id) VALUES ('Charente', 17);
INSERT INTO regions (region_name, country_id) VALUES ('Charente-Maritime', 17);
INSERT INTO regions (region_name, country_id) VALUES ('Gironde', 17);

/* Create diseases */
INSERT INTO diseases (name) VALUES ('Dengue Virus');
INSERT INTO diseases (name) VALUES ('West Nile Virus');

/* Create disease alerts for West Nile*/
INSERT INTO disease_alerts (disease_id, country_id, region_id, alert_level, start_date, end_date)
VALUES (2, null, 1, 5, '2024-05-01', '2024-11-30'),
       (2, null, 2, 5, '2024-05-01', '2024-11-30'),
       (2, null, 10, 5, '2024-05-01', '2024-11-30'),
       (2, null, 11, 5, '2024-05-01', '2024-11-30'),
       (2, null, 12, 5, '2024-05-01', '2024-11-30'),
       (2, null, 4, 5, '2024-05-01', '2024-11-30'),
       (2, null, 5, 5, '2024-05-01', '2024-11-30'),
       (2, null, 6, 5, '2024-05-01', '2024-11-30'),
       (2, null, 7, 5, '2024-05-01', '2024-11-30'),
       (2, null, 8, 5, '2024-05-01', '2024-11-30');

/* Create disease alerts for Dengue */
INSERT INTO disease_alerts (disease_id, country_id, region_id, alert_level, start_date, end_date)
VALUES (1, null, 1, 5, '2014-05-01', null),
       (1, null, 2, 5, '2014-05-01', null),
       (1, null, 3, 5, '2014-05-01', null),
       (1, null, 4, 5, '2014-05-01', null),
       (1, null, 5, 5, '2014-05-01', null),
       (1, null, 6, 5, '2014-05-01', null),
       (1, null, 7, 5, '2014-05-01', null),
       (1, null, 8, 5, '2014-05-01', null),
       (1, null, 9, 5, '2014-05-01', null);

/* Create Users */
INSERT INTO users
(user_id, email, is_staff, nhs_number, name, password, salt, created)
VALUES (1, 'testing@cardiff.ac.uk', 0, 123456789, 'John Doe', '$2a$10$n.xD6Lq.K9cLg3XDyoYv6u8FVIOi1R61QZvZxWzdv9d2UrVw3lSdu', 'PGAalri6yPgWRPv18UxDgQ==', CURRENT_DATE),
       (2, 'testing2@cardiff.ac.uk', 0, 987654321, 'Jane Doe', 'password', 'salt', CURRENT_DATE);