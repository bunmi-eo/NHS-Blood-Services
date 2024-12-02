// Global Variables (local memory)
let alertForm;
document.addEventListener('DOMContentLoaded', function() {
    const selectionType = document.getElementById('selectionType');
    const countryContainer = document.getElementById('countryContainer');
    const regionContainer = document.getElementById('regionContainer');
    const quarantineToggle = document.getElementById('quarantineToggle');
    const quarantineDaysContainer = document.getElementById('quarantineDaysContainer');

    // Dynamic selection type handling
    selectionType.addEventListener('change', function() {
        countryContainer.style.display = this.value === 'COUNTRY' ? 'block' : 'none';
        regionContainer.style.display = this.value === 'REGION' ? 'block' : 'none';
    });

    // Quarantine days visibility
    quarantineToggle.addEventListener('change', function() {
        quarantineDaysContainer.style.display = this.checked ? 'block' : 'none';
    });

    // Form validation
    const form = document.getElementById('alertForm');
    form.addEventListener('submit', function(event) {
        if (!form.checkValidity()) {
            event.preventDefault();
            event.stopPropagation();
        }
        form.classList.add('was-validated');
    });

    // Date validation
    const startDateInput = document.getElementById('startDate');
    const endDateInput = document.getElementById('endDate');

    endDateInput.addEventListener('change', function() {
        if (new Date(startDateInput.value) > new Date(this.value)) {
            this.setCustomValidity('End date must be after start date');
        } else {
            this.setCustomValidity('');
        }
    });
});
class Alert {
    /**
     * Loads the travel questionnaire form components
     */
    static load() {
        // Construct alertForm
        alertForm = new Alert()

        // Load the form info
        alertForm.renderForm("alert-form")
        alertForm.renderForm("country")
        alertForm.renderForm("region")
        alertForm.renderForm("message")
        alertForm.renderForm("start-date")
        alertForm.renderForm("end-date")
        alertForm.renderForm("quarantine-days")

    }

    /**
     * Submits the form
     */
    static async submitForm() {
        // Set the button to a loading state and I want the spinner to acc work
        document.getElementById("form-submit").innerHTML = "<span class='spinner-border spinner-border-sm' role='status' aria-hidden='true'></span> Submitting...";
        document.getElementById("form-submit").disabled = true;

        // Compile the data from the form
        let data = alertForm.compileData();

        // Check if the data is null
        if (data === null) {
            document.getElementById("errors").innerHTML = ErrorFactory.renderBanner(400, "Please fill out all fields correctly.");
        }
        else {
            // Send the data to the server
            const response = await fetch("/api/alert/add/form", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                },
                body: JSON.stringify({"data": data})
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
        //document.getElementById("questionnaire-submit").innerHTML = "Submit Questionnaire";
        //document.getElementById("questionnaire-submit").disabled = false;
    }
}

