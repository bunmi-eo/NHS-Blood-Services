class DiseaseSymptoms {
    static diseases = [
        { diseaseId: 1, name: "HIV/AIDS" },
        { diseaseId: 2, name: "Hepatitis B" },
        { diseaseId: 3, name: "Hepatitis C" },
        { diseaseId: 4, name: "Syphilis" },
        { diseaseId: 5, name: "Malaria" },
        { diseaseId: 6, name: "Leukemia" },
        { diseaseId: 7, name: "Lymphoma" },
        { diseaseId: 8, name: "Sickle Cell Disease" },
        { diseaseId: 9, name: "Chagas Disease" },
        { diseaseId: 10, name: "Tuberculosis" },
    ];

    static populateDiseaseDropdown() {
        const diseaseSelect = document.getElementById('disease-name');

        // Add each disease to the dropdown
        this.diseases.forEach(disease => {
            const option = document.createElement('option');
            option.value = disease.diseaseId;
            option.textContent = disease.name;
            diseaseSelect.appendChild(option);
        });
    }

    static validateForm() {
        const diseaseSelect = document.getElementById('disease-name');
        const symptomsInput = document.getElementById('symptoms');
        let isValid = true;

        this.clearError(diseaseSelect);
        this.clearError(symptomsInput);

        const selectedDiseaseId = parseInt(diseaseSelect.value, 10);
        const validDisease = this.diseases.some(disease => disease.diseaseId === selectedDiseaseId);

        if (!validDisease) {
            this.showError(diseaseSelect, 'Please select a valid disease related to blood donation restrictions');
            isValid = false;
        }

        if (!symptomsInput.value.trim()) {
            this.showError(symptomsInput, 'Please enter symptoms');
            isValid = false;
        }

        return isValid;
    }

    static showError(inputElement, message) {
        const errorContainer = inputElement.closest('.addSymptoms').querySelector('.error-warning');

        if (errorContainer) {
            errorContainer.textContent = message;
            errorContainer.style.display = 'block';
            inputElement.classList.add('is-invalid');
        }
    }

    static clearError(inputElement) {
        const errorContainer = inputElement.closest('.addSymptoms').querySelector('.error-warning');

        if (errorContainer) {
            errorContainer.textContent = '';
            errorContainer.style.display = 'none';
            inputElement.classList.remove('is-invalid');
        }
    }

    static handleSubmit(event) {
        event.preventDefault();

        if (this.validateForm()) {
            const confirmModal = new bootstrap.Modal(document.getElementById('confirmModal'));
            confirmModal.show();

            const cancelButton = document.querySelector('#confirmModal .modal-footer .btn-secondary');
            const confirmButton = document.querySelector('#confirmModal .modal-footer .btn-primary');

            cancelButton.onclick = () => confirmModal.hide();

            confirmButton.onclick = async () => {
                try {
                    const diseaseSelect = document.getElementById('disease-name');
                    const symptomsInput = document.getElementById('symptoms');

                    const response = await fetch('/api/symptoms/submit', {
                        method: 'POST',
                        headers: { 'Content-Type': 'application/json' },
                        body: JSON.stringify({
                            diseaseId: parseInt(diseaseSelect.value), // Ensure integer
                            diseaseName: diseaseSelect.options[diseaseSelect.selectedIndex].text,
                            symptoms: symptomsInput.value.trim()
                        })
                    });

                    if (response.ok) {
                        diseaseSelect.value = '';
                        symptomsInput.value = '';
                        confirmModal.hide();
                        alert('Symptoms submitted successfully');
                    } else {
                        const errorText = await response.text();
                        alert(`Submission failed: ${errorText}`);
                    }
                } catch (error) {
                    alert('Error submitting symptoms');
                }
            };
        }
    }

    static init() {
        const symptomsForm = document.getElementById('symptoms-form');

        this.populateDiseaseDropdown(); // Populate the dropdown with diseases

        symptomsForm.addEventListener('submit', (event) => this.handleSubmit(event));
    }
}

document.addEventListener('DOMContentLoaded', () => DiseaseSymptoms.init());
