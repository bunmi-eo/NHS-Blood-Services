// Global Variables (local memory)
let travelHistoryForm;

//TODO: Here you might want to add another variable to hold the user search results

class StaffTravelQuestionnaire {
    /**
     * Loads the staff travel questionnaire form components
     */
    static load() {
        // Construct travelHistoryForm
        travelHistoryForm = new TravelHistoryForm()
        //TODO: You'll want to use your new global variable here to store the user search results

        // Load the drop-down form
        travelHistoryForm.renderForm("country-select")

        //TODO: You'll want to call a function to load the user search form here
    }

    /**
     * Submits the staff travel questionnaire form
     */
    static async submitForm() {
        // Set the button to a loading state
        document.getElementById("questionnaire-submit").innerHTML = "<span class='spinner-border spinner-border-sm' role='status' aria-hidden='true'></span> Submitting...";
        document.getElementById("questionnaire-submit").disabled = true;

        // Compile the data from the form
        let data = travelHistoryForm.compileData(); //TODO: This is basically getting all the data from the travel history part of the form

        //TODO: You'll want to get the data from the user search part of the form here

        // Check if the data is null
        if (data === null) {
            document.getElementById("errors").innerHTML = ErrorFactory.renderBanner(400, "Please fill out all fields correctly.");
        }
        //TODO: You'll want to check if the user search data is null here
        else {
            /* TODO: Send the data to the server, refer to the TravelQuestionnaire.js file for how to do this
            * When it comes to errors you will want to use the ErrorFactory.renderBanner method to display the error message
            * And use the response.status and response.statusText to get the status code and status message respectively
             */
        }

        // Reset the button
        document.getElementById("questionnaire-submit").innerHTML = "Submit Questionnaire";
        document.getElementById("questionnaire-submit").disabled = false;
    }
}