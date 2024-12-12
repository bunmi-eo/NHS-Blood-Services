/**
 * class that handles the region form check boxes
 */
class TravelHistoryRegionForm {
    /**
     * Handles the item change event
     * @param elementId The elementId of the form
     * @param isCountryChange If the country data has changed
     * @returns {Promise<void>} The region check boxes
     */
    static async itemChange(elementId, isCountryChange = false) {
        // Check if the country dropdown exists
        if (document.getElementById(`${elementId}-dropdown`) === null) {
            return;
        }

        // Get the selected countryId
        const countryId = document.getElementById(`${elementId}-dropdown`).value;

        // Check if the countryId is null
        if (countryId === "" || countryId === null) {
            return;
        }

        // If the country has changed, clear the region container
        if (isCountryChange) {
            document.getElementById(`${elementId}-regions`).innerHTML = "";
        }

        // Get the arrival date
        const startDate = document.getElementById(`${elementId}-startDate`).value;

        // Check if the arrival date is null
        if (startDate === "" || startDate === null) {
            return;
        }

        // Get the departure date
        const endDate = document.getElementById(`${elementId}-endDate`).value;

        // Check if the departure date is null
        if (endDate === "" || endDate === null) {
            return;
        }

        // Render the region check boxes
        await TravelHistoryRegionForm.renderForm({
            elementId: elementId,
            countryId: countryId,
            startDate: startDate,
            endDate: endDate
        });
    }

    /**
     * Renders the region check boxes
     * @param formBody The form body data
     * @returns {Promise<void>} The region check boxes
     */
    static async renderForm(formBody) {
        // Get the travel alert data
        const response = await fetch(`/api/alerts/region/searchWithCountry`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                countryId: Number(formBody.countryId),
                arrivalDate: formBody.startDate,
                departureDate: formBody.endDate
            })
        });

        if (response.ok) {
            const data = await response.json();

            // Render the region check boxes
            // First check if there are no regions
            if (data.length === 0) {
                // If there are no regions, then empty the region container
                document.getElementById(formBody.elementId+"-regions").innerHTML = "";
            }
            // Otherwise, render the region check boxes
            else {
                // Check for plural regions
                let plural = "Have you traveled to this region?";
                if (data.length > 1) {
                    plural = "Have you traveled to any of these regions?";
                }

                // Render the region check boxes
                document.getElementById(formBody.elementId+"-regions").innerHTML = `
                <div class="alert alert-danger" role="alert">
                    <h4 class="alert-heading">${plural}</h4>
                    <div id="${formBody.elementId}-regions-data">
                        ${data.map((region) => {
                            return `<div class="form-check">
                                <input class="form-check-input" type="checkbox" value="" id="${formBody.elementId}-regions-Ids-${region['regionId']}">
                                <label class="form-check-label" for="flexCheckDefault">
                                    ${region['regionName']}
                                </label>
                            </div>`
                        }).join('')}<hr>
                        <div class="form-check">
                            <input class="form-check-input" type="checkbox" value="" id="${formBody.elementId}-regions-default">
                            <label class="form-check-label" for="flexCheckDefault">
                                <b>Not sure</b> <br> (Please select if you aren't 100% sure of the region(s) you visited)
                            </label>
                        </div>
                    </div>
                </div>
                `;
            }
        }
        else {
            document.getElementById("errors").innerHTML = ErrorFactory.renderBanner(response.status, response.statusText);
        }
    }

    /**
     * Gets the form check box data
     * @param element The element to get the data from
     * @returns {(*|boolean|boolean)[]|null} The form check box data
     */
    static getFormCheck(element) {
        // Check the element is not null
        if (element.children !== null) {
            // Get the child element
            const child = element.children[0];

            // Return the id and checked status
            return [child.id, child.checked];
        }

        return null
    }

    /**
     * Compiles the data from the region form check boxes
     * @param elementId The elementId of the form
     * @returns {*[]} The data compiled
     */
    static compileData(elementId) {
        let data = [];

        if (document.getElementById(`${elementId}-regions-data`) == null) {
            return data;
        }

        // Get all the region form check boxes
        const regions = document.getElementById(`${elementId}-regions-data`).children;

        // Check if the "Not sure" checkbox is checked
        if (document.getElementById(`${elementId}-regions-default`).checked) {
            // Compile the data
            for (let i = 0; i < regions.length - 1; i++) {
                // Check if the element is <hr>
                if (regions[i].tagName === "HR") {
                    break;
                }

                let item = TravelHistoryRegionForm.getFormCheck(regions[i]);

                // Check if the item is not null
                if (item !== null) {
                    data.push(item[0].split("Ids-")[1]);
                }
            }

            // Return the data
            return data;
        }

        // Otherwise, compile the data
        for (let i = 0; i < regions.length; i++) {
            // Check if the element is <hr>
            if (regions[i].tagName === "HR") {
                break;
            }

            let item = TravelHistoryRegionForm.getFormCheck(regions[i]);

            // Check if the item is not null
            if (item !== null) {
                // Add the regionId to the data array, if the checkbox is ticked
                if (item[1]) {
                    data.push(item[0].split("Ids-")[1]);
                }
            }
        }

        // Return the data
        return data;
    }
}