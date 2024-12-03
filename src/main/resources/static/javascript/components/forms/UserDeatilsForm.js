class UserDetailsForm {
    static renderForm(elementId) {
        document.getElementById(elementId).innerHTML = `
            <div id="${elementId}-user-form" class="container-md rounded p-4 bg-light">
                <label for="name" class="form-label">Name</label>
                <input id="name" type="text" class="form-control" required><br>
                <label for="email" class="form-label">Email</label>
                <input id="email" type="email" class="form-control" required><br>
                <label for="nhsNumber" class="form-label">NHS Number</label>
                <input id="nhsNumber" type="text" class="form-control" required>
            </div>
        `;
    }

    static compileData() {
        return {
            name: document.getElementById("name").value,
            email: document.getElementById("email").value,
            nhsNumber: document.getElementById("nhsNumber").value,
        };
    }
}
