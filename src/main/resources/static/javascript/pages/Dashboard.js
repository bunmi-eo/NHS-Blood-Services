$(document).ready(function() {
    $.ajax({
        url: '/api/forms/last-filled/travel-history',
        method: 'GET',
        success: function(data) {
            $('#last-filled-travel-history').text(data);
        },
        error: function(xhr, status, error) {
            console.error('Error fetching last filled date:', error);
        }
    });
});