// External JavaScript file (sort.js)

function sortByAlertLevel(order) {
    let alertsContainer = document.querySelector('.container');
    let diseaseCards = document.querySelectorAll('.disease-card');

    // Convert NodeList to an array for sorting
    let diseaseCardsArray = Array.from(diseaseCards);

    // Sort the diseaseCards by alert level
    diseaseCardsArray.sort(function (a, b) {
        let alertLevelA = a.querySelector('.badge').textContent.trim();
        let alertLevelB = b.querySelector('.badge').textContent.trim();

        // Convert alert levels to numbers for comparison
        let levelA = parseInt(alertLevelA);
        let levelB = parseInt(alertLevelB);

        if (order === 'asc') {
            return levelA - levelB;
        } else {
            return levelB - levelA;
        }
    });

    // Reorder the disease cards in the DOM based on sorted order
    diseaseCardsArray.forEach(card => {
        alertsContainer.appendChild(card); // Move the card to its new position
    });
}

function sortByCountry() {
    let alertsContainer = document.querySelector('.container');
    let countrySections = document.querySelectorAll('.alert');

    // Convert NodeList to an array for sorting
    let countrySectionsArray = Array.from(countrySections);

    // Sort the countrySections alphabetically by country name
    countrySectionsArray.sort(function (a, b) {
        let countryA = a.querySelector('.text-primary').textContent.trim().toLowerCase();
        let countryB = b.querySelector('.text-primary').textContent.trim().toLowerCase();

        return countryA.localeCompare(countryB);
    });

    // Reorder the country sections in the DOM based on sorted order
    countrySectionsArray.forEach(section => {
        alertsContainer.appendChild(section); // Move the section to its new position
    });
}
