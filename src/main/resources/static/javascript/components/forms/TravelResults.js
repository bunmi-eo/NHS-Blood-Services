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
      <form>
        <!-- Select Dropdown -->
        <div class="mb-3">
          <label for="donorStatus" class="form-label">Select Donor Status:</label>
          <select id="donorStatus" class="form-select">
            <option value="" disabled selected>Select an option</option>
            <option>Donor can donate</option>
            <option>Donor needs additional testing</option>
            <option>Donor should donate in 6 months</option>
            <option>Donor can never donate</option>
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
});
