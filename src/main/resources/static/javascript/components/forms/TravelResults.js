document.addEventListener("DOMContentLoaded", () => {
    const openPanelButton = document.createElement("button");
    openPanelButton.className = "btn btn-primary position-fixed";
    openPanelButton.style.bottom = "20px";
    openPanelButton.style.right = "20px";
    openPanelButton.textContent = "Set Donor Status";

    const panelContainer = document.createElement("div");
    panelContainer.className = "offcanvas offcanvas-end";
    panelContainer.id = "donorPanel";
    panelContainer.tabIndex = "-1";
    panelContainer.setAttribute("aria-labelledby", "donorPanelLabel");
    panelContainer.innerHTML = `
    <div class="offcanvas-header">
      <h3 class="offcanvas-title" id="donorPanelLabel">Donor Status</h3>
      <button type="button" class="btn-close" data-bs-dismiss="offcanvas" aria-label="Close"></button>
    </div>
    <div class="offcanvas-body">
      <div id="currentTravelResult">
        <!-- Current travel result will be inserted here -->
      </div>
      <div class="border p-3 mb-3" style="border-radius: 8px; border: 2px solid #ddd; background-color: #f9f9f9;">
      <h5>Set New Donor Status</h5>
      <form id="donorStatusForm">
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
        <div class="mb-3">
          <label for="donorNotes" class="form-label">Notes:</label>
          <textarea id="donorNotes" class="form-control" rows="4" placeholder="Enter any additional information here"></textarea>
        </div>
        <button type="submit" class="btn btn-success">Submit</button>
      </form>
      </div>
    </div>
  `;

    document.body.appendChild(openPanelButton);
    document.body.appendChild(panelContainer);

    openPanelButton.addEventListener("click", () => {
        const offcanvasElement = document.querySelector("#donorPanel");
        const offcanvas = new bootstrap.Offcanvas(offcanvasElement);
        offcanvas.show();

        // Fetch current travel result when panel opens
        const userId = window.location.pathname.split('/')[2];
        if (!userId) {
            alert("User ID not found.");
            return;
        }

        fetch(`/DonorAlerts/${userId}/currentTravelResult`)
            .then(response => response.json())
            .then(data => {
                if (data) {
                    // Display the current travel result if available
                    const currentResultDiv = document.getElementById("currentTravelResult");
                    const decision = data.decision;
                    const notes = data.notes ? data.notes : "No additional notes";

                    // Create and insert current result display
                    currentResultDiv.innerHTML = `
                        <div class="border p-3 mb-3" style="border-radius: 8px; border: 2px solid #ddd; background-color: #f9f9f9;">
                            <h5>Current Donor Status:</h5>
                            <p><strong>Donor Status:</strong> ${getDecisionText(decision)}</p>
                            <p><strong>Notes:</strong> ${notes}</p>
                        </div>
                    `;
                }
            })
            .catch(error => console.error("Error fetching current travel result:", error));
    });

    // Handle form submission
    const donorStatusForm = document.getElementById('donorStatusForm');
    donorStatusForm.addEventListener('submit', (e) => {
        e.preventDefault();

        const donorStatus = document.getElementById('donorStatus').value;
        const donorNotes = document.getElementById('donorNotes').value;
        const userId = window.location.pathname.split('/')[2];

        // Check if userId exists
        if (!userId) {
            const warningMessage = document.createElement('div');
            warningMessage.className = 'alert alert-danger mt-3';
            warningMessage.textContent = 'User ID not found. Cannot submit the form.';
            donorStatusForm.appendChild(warningMessage);

            setTimeout(() => {
                warningMessage.remove();
            }, 3000);
            return;
        }

        if (donorStatus === "") {
            const warningMessage = document.createElement('div');
            warningMessage.className = 'alert alert-warning mt-3';
            warningMessage.textContent = 'Please select a valid donor status before submitting.';
            donorStatusForm.appendChild(warningMessage);

            setTimeout(() => {
                warningMessage.remove();
            }, 3000);
        } else {
            const formData = {
                userId: userId,
                decision: donorStatus,
                notes: donorNotes
            };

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
                    const offcanvasElement = document.querySelector("#donorPanel");
                    const offcanvas = new bootstrap.Offcanvas(offcanvasElement);
                    offcanvas.hide();

                    const successMessage = document.createElement('div');
                    successMessage.className = 'alert alert-success mt-3';
                    successMessage.textContent = 'Form Submitted';
                    donorStatusForm.appendChild(successMessage);

                    setTimeout(() => {
                        successMessage.remove();
                    }, 3000);

                    // Refresh the current travel result display
                    fetchCurrentTravelResult();
                })
                .catch((error) => {
                    console.error('Error:', error);
                });
        }
    });

    // Function to refresh the current travel result after submission
    function fetchCurrentTravelResult() {
        const userId = window.location.pathname.split('/')[2];
        fetch(`/DonorAlerts/${userId}/currentTravelResult`)
            .then(response => response.json())
            .then(data => {
                if (data) {
                    const currentResultDiv = document.getElementById("currentTravelResult");
                    const decision = data.decision;
                    const notes = data.notes ? data.notes : "No additional notes";

                    currentResultDiv.innerHTML = `
                        <div class="border p-3 mb-3" style="border-radius: 8px; border: 2px solid #ddd; background-color: #f9f9f9;">
                            <h5>Current Travel Result:</h5>
                            <p><strong>Donor Status:</strong> ${getDecisionText(decision)}</p>
                            <p><strong>Notes:</strong> ${notes}</p>
                        </div>
                    `;
                }
            })
            .catch(error => console.error("Error fetching current travel result:", error));
    }

    // Helper function to translate decision value into a human-readable text
    function getDecisionText(decision) {
        switch (decision) {
            case 1:
                return "Donor can donate";
            case 2:
                return "Donor needs additional testing";
            case 3:
                return "Donor should donate in 6 months";
            case 4:
                return "Donor can never donate";
            default:
                return "No decision";
        }
    }
});
