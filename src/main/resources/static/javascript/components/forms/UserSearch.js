class UserSearch {
    /**
     * Searches for a user based on the input value
     */
    static async searchForUser() {
        const searchQuery = document.getElementById('user-search').value;

        if (searchQuery.length >= 2) {
            const response = await fetch(`/api/users/search/${searchQuery}`);

            if (response.ok) {
                const data = await response.json();
                document.getElementById('user-dropdown-container').innerHTML = UserSearch.renderDropDown(data);
            } else {
                document.getElementById('user-dropdown-container').innerHTML = "Error fetching users.";
            }
        } else {
            document.getElementById('user-dropdown-container').innerHTML = "";
        }
    }

    /**
     * Renders a drop-down for the user to select a user
     * @param {Array} data - List of users to render in the dropdown
     * @returns {string} HTML string for dropdown
     */
    static renderDropDown(data) {
        if (data.length === 0) {
            return "<div>No users found matching your search.</div>";
        }

        return `<ul class="list-group">
            ${data.map(user => `
                <li class="list-group-item d-flex justify-content-between align-items-center">
                    ${user.name} (${user.email})
                    <button class="btn btn-info btn-sm" onclick="UserSearch.selectUser(${user.userId}, '${user.name}', '${user.email}')">Select</button>
                </li>`).join('')}
        </ul>`;
    }

    /**
     * Selects a user and displays the selected user's details below the search box
     * @param {number} userId - ID of the selected user
     * @param {string} name - Name of the selected user
     * @param {string} email - Email of the selected user
     */
    static async selectUser(userId, name, email) {
        const selectedUserContainer = document.getElementById('selected-user-container');
        selectedUserContainer.innerHTML = `
        <div class="alert alert-success" data-user-id="${userId}">
            <strong>Selected User:</strong> ${name} (${email})
        </div>
    `;
        selectedUserId = userId; // Update the global variable
    }
}
