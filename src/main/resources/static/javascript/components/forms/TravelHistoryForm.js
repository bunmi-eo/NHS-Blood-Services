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
        else if (data.length === 0) {
            return `<div id="${elementId}-dropdown-container"></div>`;
        }
        else if (data.length === 1) {
            return `
                <div id="${elementId}-dropdown-container">
                    <label for="${elementId}-dropdown-placeholder" class="form-label">Chosen country</label>
                    <input value="${data[0]['countryName']}" id="${elementId}-dropdown-placeholder" type="text" class="form-control" disabled readonly>
                    <input value="${data[0]['countryId']}" id="${elementId}-dropdown" type="hidden">
                </div>
            `
        }

        return `
            <div id="${elementId}-dropdown-container">
                <label for="${elementId}-dropdown" class="form-label">Please choose a country</label>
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

    }

    renderForm(componentElementId) {
        // Create a new elementID using a UUID
        const elementId = crypto.randomUUID();

        // Add the elementId to the list of elementIds
        this.elementIds.push(elementId);

        // Render the form
        document.getElementById(componentElementId).innerHTML += `
            <div class="container-fluid" id="${elementId}">
                <label for="${elementId}-search" class="form-label">Search for a country</label>
                <input id="${elementId}-search" type="text" class="form-control" placeholder="Start typing a country name..." onchange="TravelHistoryForm.searchForCountry('${elementId}')"><br>
                ${TravelHistoryForm.renderDropDown(elementId)}
            </div>
        `
    }
}