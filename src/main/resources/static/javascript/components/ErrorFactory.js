class ErrorFactory {
    /**
     * Renders a banner based on the code and message provided.
     * @param code The status code
     * @param message The message to display
     * @returns {string} The HTML to render the banner
     */
    static renderBanner(code, message) {
        if (code >= 200 && code < 300) {
            return `
                <div class="alert alert-success" role="alert">
                    <h4 class="alert-heading">Success!</h4>
                    <p>${message}</p>
                </div>
            `
        }
        else if (code >= 400 && code < 500) {
            return `
                <div class="alert alert-warning" role="alert">
                    <h4 class="alert-heading">Something is wrong with your request!</h4>
                    <p>${message}</p>
                </div>
            `
        }
        else if (code === 500) {
            return `
                <div class="alert alert-danger" role="alert">
                    <h4 class="alert-heading">Internal Server Error!</h4>
                    <p>An error occurred on the server, please try again later.</p>
                </div>
            `
        }
        else if (code === 1000) {
            return `
                <div class="alert alert-warning" role="alert">
                    ${message}
                </div>
            `
        }
        else {
            return `
                <div class="alert alert-danger" role="alert">
                    <h4 class="alert-heading">Error!</h4>
                    <p>An unknown error occurred, please try again later.</p>
                </div>
            `
        }
    }
}