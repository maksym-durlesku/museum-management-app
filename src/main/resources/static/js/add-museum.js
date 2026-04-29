import { csrfHeaderName, csrfToken } from "./csrf.js";

const addMuseumForm = document.querySelector('#add-museum-form');

if (addMuseumForm) {
    addMuseumForm.addEventListener('submit', async (e) => {
        e.preventDefault();

        const name = document.querySelector('#name')?.value ?? '';
        const location = document.querySelector('#location')?.value ?? '';
        const establishedDate = document.querySelector('#establishedDate')?.value || null;
        const visitorCapacity = Number(document.querySelector('#visitorCapacity')?.value);
        const rating = Number(document.querySelector('#rating')?.value);
        const type = document.querySelector('#type')?.value || null;
        const isPublic = document.querySelector('#isPublic')?.checked ?? false;
        const imageFileName = document.querySelector('#imageFileName').value.trim();
        const exhibitSelect = document.querySelector('#exhibitIds');
        const exhibitIds = exhibitSelect
            ? Array.from(exhibitSelect.selectedOptions).map(o => Number(o.value))
            : [];

        const jsonObj = {
            name,
            location,
            establishedDate,
            visitorCapacity,
            rating,
            type,
            isPublic,
            imageFileName,
            exhibitIds
        };

        try {
            const response = await fetch('/api/museums', {
                method: 'POST',
                body: JSON.stringify(jsonObj),
                headers: {
                    'Accept': 'application/json',
                    'Content-Type': 'application/json',
                    [csrfHeaderName]: csrfToken
                }
            });

            if (response.ok) {
                const created = await response.json();
                alert('The museum has been created. ID: ' + created.id);

                const result = document.querySelector('#created-result');
                if (result) {
                    result.classList.remove('d-none');
                    result.innerHTML = `
            Created museum: <b>${escapeHtml(created.name)}</b> (ID: ${created.id})
            <br>
            <a href="/museums/${created.id}">Open details</a>
          `;
                }

                addMuseumForm.reset();

            } else if (response.status === 400) {
                const text = await response.text();
                console.warn('400 response:', text);
                alert('Bad request: validation failed. Check inputs.');
            } else {
                alert('An error occurred');
            }
        } catch (err) {
            console.error(err);
            alert('Network/JS error. Check console.');
        }
    });
}

function escapeHtml(str) {
    return String(str)
        .replaceAll('&', '&amp;')
        .replaceAll('<', '&lt;')
        .replaceAll('>', '&gt;')
        .replaceAll('"', '&quot;')
        .replaceAll("'", '&#039;');
}