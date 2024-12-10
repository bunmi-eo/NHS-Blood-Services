document.addEventListener("DOMContentLoaded", () => {
    // Create the button that opens the panel
    const openPanelButton = document.createElement("button");
    openPanelButton.className = "btn btn-primary position-fixed";
    openPanelButton.style.bottom = "20px";
    openPanelButton.style.right = "20px";
    openPanelButton.textContent = "Set Donor Status";

    // Create the panel container
    const panelContainer = document.createElement("div");
    panelContainer.className = "offcanvas offcanvas-end";
    panelContainer.id = "donorPanel";
    panelContainer.tabIndex = "-1";
    panelContainer.setAttribute("aria-labelledby", "donorPanelLabel");
    panelContainer.innerHTML = `
    <div class="offcanvas-header">
      <h5 class="offcanvas-title" id="donorPanelLabel">Donor Status</h5>
      <button type="button" class="btn-close" data-bs-dismiss="offcanvas" aria-label="Close"></button>
    </div>
    <div class="offcanvas-body">
      <form id="donorStatusForm">
        <!-- Select Dropdown -->
        <div class="mb-3">
          <label for="donorStatus" class="form-label">Select Donor Status:</label>
          <select id="donorStatus" class="form-select">
            <option value="" disabled selected>Select an option</option>
            <option value="1">Donor can donate</option>
            <option value="2">Donor needs additional testing</option>
            <option value="3">Donor should donate in 6 months</option>
            <option value="4">Donor can never donate</option>
          </select>
        </div>

        <!-- Notes Textbox -->
        <div class="mb-3">
          <label for="donorNotes" class="form-label">Notes:</label>
          <textarea id="donorNotes" class="form-control" rows="4" placeholder="Enter any additional information here"></textarea>
        </div>

        <!-- Submit Button -->
        <button type="submit" class="btn btn-success">Submit</button>
      </form>
    </div>
  `;

    // Append the button and panel to the body
    document.body.appendChild(openPanelButton);
    document.body.appendChild(panelContainer);

    // Add event listener to open the panel
    openPanelButton.addEventListener("click", () => {
        const offcanvasElement = document.querySelector("#donorPanel");
        const offcanvas = new bootstrap.Offcanvas(offcanvasElement);
        offcanvas.show();
    });

    // Handle form submission
    const donorStatusForm = document.getElementById('donorStatusForm');
    donorStatusForm.addEventListener('submit', (e) => {
        e.preventDefault(); // Prevent page reload on form submit

        const donorStatus = document.getElementById('donorStatus').value;
        const donorNotes = document.getElementById('donorNotes').value;
        const userId = window.location.pathname.split('/')[2];

        // Check if the user selected a valid option from the dropdown
        if (donorStatus === "") {
            // Display a warning message if no valid option is selected
            const warningMessage = document.createElement('div');
            warningMessage.className = 'alert alert-warning mt-3';
            warningMessage.textContent = 'Please select a valid donor status before submitting.';

            // Append the warning message under the form
            donorStatusForm.appendChild(warningMessage);

            // Auto-hide the warning message after 3 seconds
            setTimeout(() => {
                warningMessage.remove();
            }, 3000);
        } else {
            // Prepare data for submission if valid selection is made
            const formData = {
                userId: userId,
                decision: donorStatus,
                notes: donorNotes
            };

            // Send the data to the backend
            fetch(`/DonorAlerts/${userId}/saveTravelResult`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify(formData)
            })
                .then(response => response.json())
                .then(data => {
                    console.log('Success:', data);
                    // Optionally close the panel or give feedback to the user
                    const offcanvasElement = document.querySelector("#donorPanel");
                    const offcanvas = new bootstrap.Offcanvas(offcanvasElement);
                    offcanvas.hide();

                    // Create success message and append it below the form
                    const successMessage = document.createElement('div');
                    successMessage.className = 'alert alert-success mt-3';
                    successMessage.textContent = 'Form Submitted';

                    // Append the success message right under the form
                    donorStatusForm.appendChild(successMessage);

                    // Auto-hide the message after 3 seconds
                    setTimeout(() => {
                        successMessage.remove();
                    }, 3000);
                })
                .catch((error) => {
                    console.error('Error:', error);
                });
        }
    });
});
