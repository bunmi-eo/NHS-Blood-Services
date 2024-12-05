const UserCreation = {
    init: function () {
        const buttonContainer = document.getElementById('user-creation-container'); // Fixed container

        // Add "Can't find user" button
        const button = document.createElement('button');
        button.textContent = "Can't find user?";
        button.className = 'btn btn-secondary mt-3';
        button.onclick = UserCreation.showForm;
        buttonContainer.appendChild(button);

        // Center the button using Bootstrap classes
        buttonContainer.classList.add('d-flex', 'justify-content-center');
    },

    showForm: function () {
        // Check if form already exists to prevent duplicates
        if (document.getElementById('new-user-form')) return;

        const container = document.getElementById('user-dropdown-container');

        // Create the form dynamically
        const form = document.createElement('div');
        form.id = 'new-user-form';
        form.className = 'mt-3 p-3 bg-light rounded';

        form.innerHTML = `
            <h5>Add New User</h5>
            <form id="user-form">
                <div class="mb-3">
                    <label for="new-user-name" class="form-label">Name</label>
                    <input id="new-user-name" type="text" class="form-control" required>
                </div>
                <div class="mb-3">
                    <label for="new-user-email" class="form-label">Email</label>
                    <input id="new-user-email" type="email" class="form-control" required>
                </div>
                <div class="mb-3">
                    <label for="new-user-nhs" class="form-label">NHS Number</label>
                    <input id="new-user-nhs" type="number" class="form-control" required>
                </div>
                <button type="button" class="btn btn-primary" onclick="UserCreation.submitForm()">Submit</button>
            </form>
        `;

        container.appendChild(form);

        // Hide the "Can't find user?" button once the form is shown
        const buttonContainer = document.getElementById('user-creation-container');
        buttonContainer.style.display = 'none';
    },

    submitForm: async function () {
        // Collect form data
        const name = document.getElementById('new-user-name').value;
        const email = document.getElementById('new-user-email').value;
        const nhsNumber = document.getElementById('new-user-nhs').value;

        // Validate inputs (basic example)
        if (!name || !email || !nhsNumber) {
            alert("Please fill in all fields.");
            return;
        }

        // Create payload
        const userPayload = { name, email, nhsNumber };

        // Send data to backend
        try {
            const response = await fetch('/api/create/user', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(userPayload)
            });

            if (response.ok) {
                alert("User added successfully!");
                document.getElementById('new-user-form').remove();
            } else {
                // Handle the case when email already exists
                const errorMessage = await response.text();
                alert(errorMessage);  // Display the error message from the backend
            }
        } catch (error) {
            console.error("Error:", error);
            alert("Error adding user.");
        }
    }
};

// Initialize when the page loads
document.addEventListener('DOMContentLoaded', UserCreation.init);
