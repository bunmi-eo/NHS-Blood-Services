class TravelHistoryForm {
    // List of Element IDs
    elementIds = [];

    static async searchForCountry(elementId) {
        const response = await fetch(`/api/country/search/${document.getElementById(elementId+"-search").value}`);

        if (response.ok) {
            const data = await response.json();

            // Render the drop-down
            document.getElementById(elementId+"-dropdown").innerHTML = TravelHistoryForm.renderDropDown(elementId, data)
        }
        else {
            document.getElementById("errors").innerHTML = ErrorFactory.renderBanner(response.status, response.statusText);
        }
    }

    static renderDropDown(elementId, data = null) {
        // Check if there is no data
        if (data == null) {
            return `
                <select id="${elementId}-dropdown" name="${elementId}-dropdown">
                </select>
            `
        }

        return `
            <select id="${elementId}-dropdown" name="${elementId}-dropdown">
                ${data.map((country) => {
                    return `
                        <option value="${country['countryId']}">${country['countryName']}</option>
                    `
                })}
            </select>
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
                <input id="${elementId}-search" type="text" placeholder="Search for a country" onchange="TravelHistoryForm.searchForCountry('${elementId}')"><br>
                ${TravelHistoryForm.renderDropDown(elementId)}
            </div>
        `
    }
}