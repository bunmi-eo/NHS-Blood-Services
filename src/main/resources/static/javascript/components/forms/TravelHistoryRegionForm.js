class TravelHistoryRegionForm {
    static async itemChange(elementId) {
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

    }
}