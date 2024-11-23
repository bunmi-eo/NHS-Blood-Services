// Global Variables (local memory)
let travelHistoryForm;

class TravelQuestionnaire {
    /**
     * Loads the travel questionnaire form components
     */
    static load() {
        // Construct travelHistoryForm
        travelHistoryForm = new TravelHistoryForm()

        // Load the drop-down form
        travelHistoryForm.renderForm("country-select")
    }

    /**
     * Submits the travel questionnaire form
     */
    static async submitForm() {
        // Set the button to a loading state
        document.getElementById("questionnaire-submit").innerHTML = "<span class='spinner-border spinner-border-sm' role='status' aria-hidden='true'></span> Submitting...";
        document.getElementById("questionnaire-submit").disabled = true;

        // Compile the data from the form
        let data = travelHistoryForm.compileData();
        
        console.log(data)

        // Check if the data is null
        if (data === null) {
            document.getElementById("errors").innerHTML = ErrorFactory.renderBanner(400, "Please fill out all fields correctly.");
        }
        else {
            // Send the data to the server
            const response = await fetch("/api/questionnaire/travel", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                },
                body: JSON.stringify(data)
            });

            // Check if the response is OK
            if (response.ok) {
                document.getElementById("errors").innerHTML = ErrorFactory.renderBanner(200, "Questionnaire submitted successfully.");
            }
            // Otherwise, display an error message
            else {
                document.getElementById("errors").innerHTML = ErrorFactory.renderBanner(response.status, response.statusText);
            }
        }

        // Reset the button
        document.getElementById("questionnaire-submit").innerHTML = "Submit Questionnaire";
        document.getElementById("questionnaire-submit").disabled = false;
    }
}

