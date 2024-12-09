document.addEventListener("DOMContentLoaded", function () {
    const form = document.getElementById("symptomsForm");
    const confirmModal = new bootstrap.Modal(document.getElementById("confirmModal"));
    const confirmSubmitButton = document.getElementById("confirmSubmit");

    // Prevent default form submission and show the modal
    form.addEventListener("submit", function (event) {
        event.preventDefault(); // Prevent form submission
        SymptomsForm.formConfirmation(); // Trigger modal
    });

    // Attach behavior to the "Confirm" button in the modal
    confirmSubmitButton.addEventListener("click", function () {
        form.submit(); // Submit the form programmatically
    });
});

const SymptomsForm = {
    formConfirmation: function () {
        // Show the confirmation modal
        const modalElement = document.getElementById("confirmModal");
        const modalInstance = new bootstrap.Modal(modalElement);
        modalInstance.show();
    }
};
