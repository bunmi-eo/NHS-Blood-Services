class TravelHistoryForm {
    // List of Element IDs
    elementIds = [];

    static async searchForCountry(elementId) {
        const response = await fetch(`/api/country/search/${document.getElementById(elementId+"-search").value}`);

        if (response.ok) {
            const data = await response.json();

            // Render the drop-down
            document.getElementById(elementId+"-dropdown-container").innerHTML = TravelHistoryForm.renderDropDown(elementId, data)
        }
        else if (response.status >= 400 && response.status < 500) {
            // Clear the drop-down
            document.getElementById(elementId+"-dropdown-container").innerHTML = TravelHistoryForm.renderDropDown(elementId, null)
        }
        else {
            document.getElementById("errors").innerHTML = ErrorFactory.renderBanner(response.status, response.statusText);
        }
    }

    static renderDropDown(elementId, data = null) {
        // Check if there is no data
        if (data == null) {
            return `<div id="${elementId}-dropdown-container"></div>`;
        }
        // Check if are no countries found display a message
        else if (data.length === 0) {
            return `<div id="${elementId}-dropdown-container">${ErrorFactory.renderBanner(1000, "No countries match the name you entered.")}</div>`;
        }
        // If there is only one country, then render a text input
        else if (data.length === 1) {
            return `
                <div id="${elementId}-dropdown-container">
                    <label for="${elementId}-dropdown-placeholder" class="form-label">Chosen Country</label>
                    <input value="${data[0]['countryName']}" id="${elementId}-dropdown-placeholder" type="text" class="form-control" disabled readonly>
                    <input value="${data[0]['countryId']}" id="${elementId}-dropdown" type="hidden">
                </div>
            `
        }

        // Otherwise, render a drop-down for the user to select
        return `
            <div id="${elementId}-dropdown-container">
                <label for="${elementId}-dropdown" class="form-label">Please Choose A Country</label>
                <select class="form-select" multiple id="${elementId}-dropdown" name="${elementId}-dropdown">
                    ${data.map((country) => {
                        return `
                            <option value="${country['countryId']}">${country['countryName']}</option>
                        `
                    })}
                </select>
            </div>
        `
    }

    deleteForm(elementId) {
        // Remove the elementId from the list of elementIds
        this.elementIds = this.elementIds.filter((id) => id !== elementId);

        // Remove the form
        document.getElementById(elementId).remove();

    }

    renderForm(componentElementId) {
        // Variable that holds the add button
        const addButton = `<button id="${componentElementId}-button" class="btn btn-primary" onclick="travelHistoryForm.renderForm('${componentElementId}')">Add Another Country</button>`;

        // Remove the add button the current form
        if (document.getElementById(componentElementId+"-button") !== null) {
            document.getElementById(componentElementId+"-button").remove();
        }

        // Create a new elementID using a UUID
        const elementId = crypto.randomUUID();

        // Add the elementId to the list of elementIds
        this.elementIds.push(elementId);

        // Render the form
        document.getElementById(componentElementId).insertAdjacentHTML('beforeend', `
            <div class="container-md rounded p-4 bg-light" id="${elementId}">
                <label for="${elementId}-search" class="form-label">Search For A Country</label>
                <input id="${elementId}-search" type="text" class="form-control" placeholder="Start typing a country name..." onchange="TravelHistoryForm.searchForCountry('${elementId}')"><br>
                ${TravelHistoryForm.renderDropDown(elementId)}<br>
                <label for="${elementId}-startDate" class="form-label">Arrival Date</label>
                <input id="${elementId}-startDate" class="form-control" type="date" /><br>
                <label for="${elementId}-endDate" class="form-label">Departure Date</label>
                <input id="${elementId}-endDate" class="form-control" type="date" /><br>
                <button class="btn btn-danger" onclick="travelHistoryForm.deleteForm('${elementId}')">Remove Entry</button>
            </div><br>
            ${addButton}
        `);
    }
}