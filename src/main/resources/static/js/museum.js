const loadButton = document.querySelector('#load-exhibits');
if (loadButton) {
    const museumId = loadButton.getAttribute('data-museum-id');
    const exhibitsList = document.querySelector('#museum-exhibits');

    loadButton.addEventListener('click', async () => {
        loadButton.disabled = true;
        const response = await fetch(`/api/museums/${museumId}/exhibits`, {
            headers: {
                "Accept": "application/json"
            }
        });
        loadButton.disabled = false;
        if (response.ok) {
            const data = await response.json();

            exhibitsList.innerHTML = data.map(
                exhibit =>
                    `<li>
                        <a href="/exhibits/${exhibit.id}">
                            ${exhibit.title}
                        </a>
                        (${exhibit.category})
                    </li>`
            ).join('');
        } else {
            exhibitsList.innerHTML = '<li>There was an error</li>';
        }
    });
}