// Global Variables (local memory)
let travelHistoryForm;
let selectedUserId = null; // To store the selected user's ID

class StaffTravelQuestionnaire {
    /**
     * Loads the staff travel questionnaire form components
     */
    static load() {
        // Construct travelHistoryForm
        travelHistoryForm = new TravelHistoryForm();

        // Load the drop-down form
        travelHistoryForm.renderForm("country-select");

        // User search form is already in the HTML; we just link the selected user to our variable
        document.getElementById('selected-user-container').addEventListener('click', function () {
            const selectedUser = document.querySelector('#selected-user-container .alert');
            if (selectedUser) {
                selectedUserId = selectedUser.getAttribute('data-user-id'); // Assuming you include the user ID in the alert container
            }
        });
    }

    /**
     * Submits the staff travel questionnaire form
     */
    static async submitForm() {
        // Set the button to a loading state
        const submitButton = document.getElementById("questionnaire-submit");
        submitButton.innerHTML = "<span class='spinner-border spinner-border-sm' role='status' aria-hidden='true'></span> Submitting...";
        submitButton.disabled = true;

        // Compile the data from the travel history form
        const travelData = travelHistoryForm.compileData();

        // Check if the travel form or selected user is null
        if (travelData === null) {
            document.getElementById("errors").innerHTML = ErrorFactory.renderBanner(400, "Please fill out all fields correctly.");
            submitButton.innerHTML = "Submit Questionnaire";
            submitButton.disabled = false;
            return;
        }

        if (!selectedUserId) {
            document.getElementById("errors").innerHTML = ErrorFactory.renderBanner(400, "Please select a user.");
            submitButton.innerHTML = "Submit Questionnaire";
            submitButton.disabled = false;
            return;
        }

        try {
            // Send the data to the server
            const response = await fetch(`/api/travelQuestionnaire/${selectedUserId}`, {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify({ data: travelData })
            });

            if (response.ok) {
                document.getElementById("errors").innerHTML = "<div class='alert alert-success'>Questionnaire submitted successfully!</div>";
            } else {
                const errorText = await response.text();
                document.getElementById("errors").innerHTML = ErrorFactory.renderBanner(response.status, errorText);
            }
        } catch (error) {
            document.getElementById("errors").innerHTML = ErrorFactory.renderBanner(500, "An unexpected error occurred.");
        } finally {
            // Reset the button
            submitButton.innerHTML = "Submit Questionnaire";
            submitButton.disabled = false;
        }
    }
}
