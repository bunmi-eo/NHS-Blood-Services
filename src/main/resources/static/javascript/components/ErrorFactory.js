export class ErrorFactory {
    static renderBanner(code: number, title: string, message: string) {
        if (code >= 200 && code < 300) {
            return `
                <div class="alert alert-success" role="alert">
                    <h4 class="alert-heading">${title}</h4>
                    <p>${message}</p>
                </div>
            `
        }
        else if (code >= 400 && code < 500) {
            return `
                <div class="alert alert-warning" role="alert">
                    <h4 class="alert-heading">${title}</h4>
                    <p>${message}</p>
                </div>
            `
        }
        else if (code === 500) {
            return `
                <div class="alert alert-danger" role="alert">
                    <h4 class="alert-heading">Internal Server Error</h4>
                    <p>An error occurred on the server, please try again later.</p>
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