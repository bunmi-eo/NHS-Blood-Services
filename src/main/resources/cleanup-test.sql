/* Delete test region alerts */
DELETE FROM region_alerts
WHERE region_alert_id IN (2);

/* Delete test country alerts */
DELETE FROM country_alerts
WHERE country_alert_id IN (1);

/* Delete test symptoms */
DELETE FROM disease_symptoms
WHERE disease_symptom_id IN (1, 2);

/* Delete test diseases */
DELETE FROM diseases
WHERE disease_id IN (1);

/* Delete test travel history */
DELETE FROM travel_histories
WHERE travel_history_id IN (1, 2);

/* Delete test regions */
DELETE FROM regions
WHERE region_id IN (1, 2);

/* Delete test countries */
DELETE FROM country
WHERE country_id IN (1, 2);

/* Delete test user */
DELETE FROM users
WHERE user_id IN (1);
