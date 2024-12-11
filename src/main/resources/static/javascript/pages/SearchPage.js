class SearchPage {
    static findUsers() {
        $('#search-bar').on('input', function() {
            let query = $(this).val().trim(); // Trim whitespace from the input
            if (query.length > 0) {
                $.ajax({
                    url: '/api/UsersTableModel/search/' + encodeURIComponent(query), // Encode the query to handle special characters
                    method: 'GET',
                    success: function(data) {
                        console.log('Data received:', data);
                        $('#search-results').empty(); // Clear previous results
                        if (data.length > 0) {
                            data.forEach(function(item) {
                                $('#search-results').append('<li class="list-group-item">Name: ' + item.name + ', NHS Number: ' + item.nhsNumber + ' <a href="/DonorAlerts/' + item.userId + '">View Alerts</a></li>');
                            });
                        } else {
                            $('#search-results').append('<li class="list-group-item">No results found</li>');
                        }
                    },
                    error: function(xhr, status, error) {
                        $('#search-results').empty();
                        $('#search-results').append('<li class="list-group-item text-danger">Error fetching search results</li>');
                    }
                });
            } else {
                $('#search-results').empty(); // Clear results if the input is empty
            }
        });
    }
};