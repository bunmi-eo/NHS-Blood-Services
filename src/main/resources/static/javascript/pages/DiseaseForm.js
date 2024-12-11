class DiseaseForm {
    static formConfirmation() {
        // Get the modal element and initialize a new Bootstrap modal instance
        const modalElement = document.getElementById('confirmModal');
        const modal = new bootstrap.Modal(modalElement);

        // Reference to the form element
        const form = document.getElementById('diseaseForm');

        // Add a submit event listener to the form
        form.addEventListener('submit', (event) => {
            event.preventDefault();
            modal.show();
        });

        // Add a click event listener to the confirmation button inside the modal
        document.getElementById('confirmSubmit').addEventListener('click', () => {
            form.submit();
        });
    };
}

