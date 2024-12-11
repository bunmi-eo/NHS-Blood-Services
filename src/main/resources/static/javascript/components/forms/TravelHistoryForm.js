/**
 * Class that handles the rendering of the Travel History Form
 */
class TravelHistoryForm {
    // List of Element IDs
    elementIds = [];

    /**
     * Searches for a country based on the input value
     * @param elementId The elementId of the form
     * @returns {Promise<void>} The data to render in the drop-down
     */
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

        // Load regions check boxes
        TravelHistoryRegionForm.itemChange(elementId, true).then();
    }

    /**
     * Renders a drop-down for the user to select a country
     * @param elementId The elementId of the form
     * @param data The data to render in the drop-down
     * @returns {string} The HTML to render the drop-down
     */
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
            // Render the text input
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
                <select class="form-select" multiple id="${elementId}-dropdown" name="${elementId}-dropdown" onchange="TravelHistoryRegionForm.itemChange('${elementId}', true)">
                    ${data.map((country) => {
                        return `
                            <option value="${country['countryId']}">${country['countryName']}</option>
                        `
                    })}
                </select>
            </div>
        `
    }

    /**
     * Deletes a form
     * @param elementId The elementId of the form to delete
     */
    deleteForm(elementId) {
        // Remove the elementId from the list of elementIds
        this.elementIds = this.elementIds.filter((id) => id !== elementId);

        // Remove the form
        document.getElementById(elementId).remove();
    }

    /**
     * Creates a new form
     * @param componentElementId The elementId of the component to render the form in
     */
    renderForm(componentElementId) {
        // Variable that holds the add button
        const addButton = `<div class="text-center" id="${componentElementId}-button">
<button class="btn btn-primary" onclick="travelHistoryForm.renderForm('${componentElementId}')">Add Another Country</button></div>`;

        // Remove the add button the current form
        if (document.getElementById(componentElementId+"-button") !== null) {
            document.getElementById(componentElementId+"-button").remove();
        }

        // Create a new elementID using a UUID
        const elementId = crypto.randomUUID();

        // Add the elementId to the list of elementIds
        this.elementIds.push(elementId);

        // append the form to the componentElement
        // - Learnt about insertAdjacentHTML from https://stackoverflow.com/questions/7327056/appending-html-string-to-the-dom
        document.getElementById(componentElementId).insertAdjacentHTML('beforeend', `
            <div id="${elementId}"><div class="container-md rounded p-4 bg-light">
                <div id="${elementId}-error"></div>
                <label for="${elementId}-search" class="form-label">Search For A Country</label>
                <input id="${elementId}-search" type="text" class="form-control" placeholder="Start typing a country name..." oninput="TravelHistoryForm.searchForCountry('${elementId}')"><br>
                ${TravelHistoryForm.renderDropDown(elementId)}<br>
                <label for="${elementId}-startDate" class="form-label">Arrival Date</label>
                <input id="${elementId}-startDate" class="form-control" onchange="TravelHistoryRegionForm.itemChange('${elementId}')" type="date" /><br>
                <label for="${elementId}-endDate" class="form-label">Departure Date</label>
                <input id="${elementId}-endDate" class="form-control" onchange="TravelHistoryRegionForm.itemChange('${elementId}')" type="date" /><br>
                <div id="${elementId}-regions"></div>
                <button class="btn btn-danger" onclick="travelHistoryForm.deleteForm('${elementId}')">Remove Entry</button>
            </div><br></div>
            ${addButton}
        `);
    }

    /**
     * Compiles all the data from the forms into a single object, while also validating the data
     */
    compileData() {
        let data = [];

        // Clear global errors
        document.getElementById("errors").innerHTML = "";

        // Loop through each elementId
        for (const elementId of this.elementIds) {
            // Check if the countryId drop down exists
            if (document.getElementById(elementId+"-dropdown") === null) {
                document.getElementById(elementId + "-error").innerHTML = ErrorFactory.renderBanner(400, "Please select a country.");
                return null;
            }

            // Add the data to the data array
            data.push({
                countryId: Number(document.getElementById(elementId+"-dropdown").value),
                regionId: null,
                startDate: document.getElementById(elementId+"-startDate").value,
                endDate: document.getElementById(elementId+"-endDate").value
            });

            // Get the ticked regions
            const regions = TravelHistoryRegionForm.compileData(elementId);

            // Add the regions to the data array
            for (const region of regions) {
                data.push({
                    countryId: null,
                    regionId: Number(region),
                    startDate: document.getElementById(elementId+"-startDate").value,
                    endDate: document.getElementById(elementId+"-endDate").value
                });
            }

            // Clear the form's error data
            document.getElementById(elementId+"-error").innerHTML = "";

            // Check if the countryId is empty
            if (data[data.length-1].countryId === "") {
                document.getElementById(elementId+"-error").innerHTML = ErrorFactory.renderBanner(400, "Please select a country.");
                return null;
            }
            // Check if the startDate is empty
            else if (data[data.length-1].startDate === "") {
                document.getElementById(elementId+"-error").innerHTML = ErrorFactory.renderBanner(400, "Please enter an arrival date.");
                return null;
            }
            // Check if the endDate is empty
            else if (data[data.length-1].endDate === "") {
                document.getElementById(elementId+"-error").innerHTML = ErrorFactory.renderBanner(400, "Please enter a departure date.");
                return null;
            }
            // Check if the startDate is after the endDate
            else if (data[data.length-1].startDate > data[data.length-1].endDate) {
                document.getElementById(elementId + "-error").innerHTML = ErrorFactory.renderBanner(400, "The arrival date cannot be after the departure date.");
                return null;
            }
            // Check if the startDate is in the future
            else if (data[data.length-1].startDate > new Date().toISOString().split('T')[0]) {
                document.getElementById(elementId + "-error").innerHTML = ErrorFactory.renderBanner(400, "The arrival date cannot be in the future.");
                return null;
            }
            // Check if the endDate is in the future
            else if (data[data.length-1].endDate > new Date().toISOString().split('T')[0]) {
                document.getElementById(elementId + "-error").innerHTML = ErrorFactory.renderBanner(400, "The departure date cannot be in the future.");
                return null;
            }
        }

        return data;
    }
}