class TravelHistoryRegionForm {
    static async itemChange(elementId) {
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
                    <div id='${formBody.elementId}-regions-items'>
                        ${(data.map((region) => {
                            return `<div class="form-check" id="${formBody.elementId}-regions-parent-${region['regionId']}">
                                <input class="form-check-input" type="checkbox" value="" id="${formBody.elementId}-regions-${region['regionId']}">
                                <label class="form-check-label" for="flexCheckDefault">
                                    ${region['regionName']}
                                </label>
                            </div>`
                        })).replaceAll(',', '')}<hr>
                        <div class="form-check" id="${formBody.elementId}-regions-parent-default">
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
}