# group 6 - README.md

## Naming Conventions
- **Classes** - PascalCase
- **Methods** - camelCase
- **Variables** - camelCase
- **Constants** - UPPERCASE

**[!]** Use kebab casing for SQL table names and columns.

## File Structure
- `src/main/java/repositories` - Contains all the repository classes (for database interaction)
- `src/main/java/logic` - Contains all the service classes (for business logic)
- `src/main/java/models` - Contains all the model classes (for database tables / other objects)
- `src/main/java/controllers` - Contains all the controller classes (for handling requests)

## application.properties
Please ensure you configure your application.properties file as follows:

    spring.application.name=Group6
    spring.datasource.url=jdbc:mariadb://localhost:3306/group6
    spring.datasource.username={your username}
    spring.datasource.password={your password}
    spring.datasource.driver-class-name=org.mariadb.jdbc.Driver
    spring.jpa.hibernate.ddl-auto=update
    spring.jpa.show-sql=true
    server.servlet.session.timeout=30m
    debug=true

## Database Schema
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
    country_ID bigint DEFAULT NULL,
    FOREIGN KEY (country_ID) REFERENCES country(country_ID),
    region_ID bigint DEFAULT NULL,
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