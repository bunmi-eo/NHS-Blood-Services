// Global Variables (local memory)
let travelHistoryForm;

class TravelQuestionnaire {
    static load() {
        // Construct travelHistoryForm
        travelHistoryForm = new TravelHistoryForm()

        // Load the drop-down form
        travelHistoryForm.renderForm("country-select")
    }
}

