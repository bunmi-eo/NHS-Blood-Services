class StaffTravelQuestionnaire {
    static load() {
        // Render User Details Form
        UserDetailsForm.renderForm("user-details");

        // Render Travel History Form
        travelHistoryForm = new TravelHistoryForm();
        travelHistoryForm.renderForm("travel-history");
    }

    static async submitForm() {
        document.getElementById("submit-button").innerHTML = "<span class='spinner-border spinner-border-sm'></span> Submitting...";
        document.getElementById("submit-button").disabled = true;

        // Compile data
        const userData = UserDetailsForm.compileData();
        const travelHistoryData = travelHistoryForm.compileData();

        if (!travelHistoryData || !userData) {
            document.getElementById("errors").innerHTML = "Please fill out all fields correctly.";
            return;
        }

        const payload = { user: userData, travelHistory: travelHistoryData };

        // Submit data to the server
        const response = await fetch("/api/questionnaire/staff", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(payload),
        });

        if (response.ok) {
            document.getElementById("errors").innerHTML = "Form submitted successfully.";
        } else {
            document.getElementById("errors").innerHTML = `Error: ${response.statusText}`;
        }

        document.getElementById("submit-button").innerHTML = "Submit";
        document.getElementById("submit-button").disabled = false;
    }
}
