import { csrfHeaderName, csrfToken } from "./csrf.js";

const removeButtons = document.querySelectorAll('.remove-museum-button');
removeButtons.forEach(button => {
    const museumId = button.getAttribute('data-museum-id');

    button.addEventListener('click', async (event) => {
        event.preventDefault();
        event.stopPropagation();
        if (!confirm("Are you sure you want to delete this museum?")) {
            return;
        }
        const response = await fetch(`/api/museums/${museumId}`, {
            method: 'DELETE',
            headers: {
                'Accept': 'application/json',
                [csrfHeaderName]: csrfToken
            }
        });
        if (response.status === 204) {
            document.querySelector(`#museum-${museumId}`)?.remove();
        } else if (response.status === 404) {
            alert("Museum not found (already deleted).");
            document.querySelector(`#museum-${museumId}`)?.remove();
        } else if (response.status === 403) {
            alert("You must be logged in to delete a museum.");
        } else {
            alert("Error deleting museum");
        }
    });
});