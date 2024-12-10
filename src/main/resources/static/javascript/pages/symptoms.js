class DiseaseSymptoms {
    /**
     * Searches for diseases dynamically as user types
     */
    static async searchForDisease() {
        const searchInput = document.getElementById('disease-name');
        const searchQuery = searchInput.value.trim();
        const dropdownContainer = document.getElementById('disease-dropdown');

        // Clear previous errors
        this.clearError(searchInput);

        if (searchQuery.length >= 2) {
            try {
                const response = await fetch(`/api/diseases/search/${encodeURIComponent(searchQuery)}`);

                if (response.ok) {
                    const diseases = await response.json();

                    if (diseases.length > 0) {
                        // Create dropdown
                        dropdownContainer.innerHTML = diseases.map(disease =>
                            `<div class="dropdown-item" data-disease-id="${disease.id}">
                                ${disease.name}
                            </div>`
                        ).join('');

                        // Add click event listeners to dropdown items
                        dropdownContainer.querySelectorAll('.dropdown-item').forEach(item => {
                            item.addEventListener('click', () => {
                                searchInput.value = item.textContent.trim();
                                searchInput.dataset.selectedDiseaseId = item.dataset.diseaseId;
                                dropdownContainer.innerHTML = ''; // Clear dropdown
                            });
                        });
                    } else {
                        dropdownContainer.innerHTML = '<div class="dropdown-item">No diseases found</div>';
                    }
                } else {
                    this.showError(searchInput, 'Error searching for diseases');
                }
            } catch (error) {
                this.showError(searchInput, 'Unable to search diseases');
            }
        } else {
            dropdownContainer.innerHTML = ''; // Clear dropdown if search is too short
        }
    }

    /**
     * Validates the form before submission
     * @returns {boolean} Whether the form is valid
     */
    static validateForm() {
        const diseaseInput = document.getElementById('disease-name');
        const symptomsInput = document.getElementById('symptoms');
        let isValid = true;

        // Clear previous errors
        this.clearError(diseaseInput);
        this.clearError(symptomsInput);

        // Validate disease name
        if (!diseaseInput.value.trim() || !diseaseInput.dataset.selectedDiseaseId) {
            this.showError(diseaseInput, 'Please select a valid disease');
            isValid = false;
        }

        // Validate symptoms
        if (!symptomsInput.value.trim()) {
            this.showError(symptomsInput, 'Please enter symptoms');
            isValid = false;
        }

        return isValid;
    }

    /**
     * Shows error message for a specific input
     * @param {HTMLElement} inputElement - The input element to show error for
     * @param {string} message - The error message to display
     */
    static showError(inputElement, message) {
        // Find the error-warning div next to the input
        const errorContainer = inputElement.closest('.addSymptoms').querySelector('.error-warning');

        if (errorContainer) {
            errorContainer.textContent = message;
            errorContainer.style.display = 'block';
            inputElement.classList.add('is-invalid');
        }
    }

    /**
     * Clears error for a specific input
     * @param {HTMLElement} inputElement - The input element to clear error for
     */
    static clearError(inputElement) {
        const errorContainer = inputElement.closest('.addSymptoms').querySelector('.error-warning');

        if (errorContainer) {
            errorContainer.textContent = '';
            errorContainer.style.display = 'none';
            inputElement.classList.remove('is-invalid');
        }
    }

    /**
     * Handles form submission
     * @param {Event} event - The submit event
     */
    static handleSubmit(event) {
        event.preventDefault();

        if (this.validateForm()) {
            // Show confirmation modal
            const confirmModal = new bootstrap.Modal(document.getElementById('confirmModal'));
            confirmModal.show();

            // Add event listeners to modal buttons
            const cancelButton = document.querySelector('#confirmModal .modal-footer button:first-child');
            const confirmButton = document.querySelector('#confirmModal .modal-footer button:last-child');

            // Remove previous event listeners to prevent multiple bindings
            cancelButton.onclick = () => confirmModal.hide();

            confirmButton.onclick = async () => {
                try {
                    const diseaseInput = document.getElementById('disease-name');
                    const symptomsInput = document.getElementById('symptoms');

                    const response = await fetch('/api/symptoms/submit', {
                        method: 'POST',
                        headers: {
                            'Content-Type': 'application/json',
                        },
                        body: JSON.stringify({
                            diseaseId: diseaseInput.dataset.selectedDiseaseId,
                            diseaseName: diseaseInput.value.trim(),
                            symptoms: symptomsInput.value.trim()
                        })
                    });

                    if (response.ok) {
                        // Reset form and close modal
                        diseaseInput.value = '';
                        delete diseaseInput.dataset.selectedDiseaseId;
                        symptomsInput.value = '';
                        confirmModal.hide();

                        // Optional: Show success message
                        alert('Symptoms submitted successfully');
                    } else {
                        // Handle submission error
                        const errorText = await response.text();
                        alert(`Submission failed: ${errorText}`);
                    }
                } catch (error) {
                    alert('Error submitting symptoms');
                }
            };
        }
    }

    /**
     * Initialize form event listeners
     */
    static init() {
        const diseaseInput = document.getElementById('disease-name');
        const symptomsForm = document.getElementById('symptoms-form');

        // Add event listeners
        diseaseInput.addEventListener('input', () => this.searchForDisease());
        symptomsForm.addEventListener('submit', (event) => this.handleSubmit(event));
    }
}

// Initialize the form when the DOM is fully loaded
document.addEventListener('DOMContentLoaded', () => {
    DiseaseSymptoms.init();
});

