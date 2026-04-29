import { csrfHeaderName, csrfToken } from "./csrf.js";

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
const saveBtn = document.querySelector('#save-museum');
if (saveBtn) {
    const museumId = saveBtn.getAttribute('data-museum-id');
    const status = document.querySelector('#save-status');
    saveBtn.addEventListener('click', async () => {
        const name = document.querySelector('#edit-name').value;
        const location = document.querySelector('#edit-location').value;
        const visitorCapacity = Number(document.querySelector('#edit-capacity').value);
        const rating = Number(document.querySelector('#edit-rating').value);
        const typeRaw = document.querySelector('#edit-type').value;
        const type = (typeRaw && typeRaw.trim().length > 0) ? typeRaw : null;
        const imageFileName = document.querySelector('#edit-image').value || null;
        const isPublic = document.querySelector('#edit-public').checked;

        const jsonObj = {
            name,
            location,
            visitorCapacity,
            rating,
            type,
            isPublic,
            imageFileName
        };
        saveBtn.disabled = true;
        if (status) status.textContent = "Saving...";
        try {
            const response = await fetch(`/api/museums/${museumId}`, {
                method: "PATCH",
                body: JSON.stringify(jsonObj),
                headers: {
                    "Accept": "application/json",
                    "Content-Type": "application/json",
                    [csrfHeaderName]: csrfToken
                }
            });
            if (response.ok) {
                const updated = await response.json();

                if (status) status.textContent = "Saved";

                const h1 = document.querySelector("h1");
                if (h1) h1.textContent = updated.name;
                document.title = updated.name;

                const topType = document.querySelector('#museum-type-top');
                if (topType) topType.textContent = updated.type;

                const topLocation = document.querySelector('#museum-location-top');
                if (topLocation) topLocation.textContent = updated.location;

                const cap = document.querySelector('#museum-capacity');
                if (cap) cap.textContent = updated.visitorCapacity;

                const ratingEl = document.querySelector('#museum-rating-value');
                if (ratingEl) ratingEl.textContent = Number(updated.rating).toFixed(1);

                const typeOverview = document.querySelector('#museum-type-overview');
                if (typeOverview) typeOverview.textContent = updated.type;

                const badge = document.querySelector('#museum-public-badge');
                if (badge) {
                    badge.textContent = updated.isPublic ? "Public" : "Private";
                    badge.classList.remove('text-bg-success', 'text-bg-secondary');
                    badge.classList.add(updated.isPublic ? 'text-bg-success' : 'text-bg-secondary');
                }

                const img = document.querySelector('#museum-image');
                if (img && updated.imageFileName) {
                    img.src = updated.imageFileName.startsWith('http')
                        ? updated.imageFileName
                        : `/images/museums/${updated.imageFileName}`;
                    img.alt = updated.name;
                }

            } else if (response.status === 400) {
                if (status) status.textContent = "";
                alert("Validation error. Check inputs (name, location length, rating 0–5, capacity >= 1, type).");

            } else if (response.status === 404) {
                if (status) status.textContent = "";
                alert("Museum not found.");

            } else {
                if (status) status.textContent = "";
                alert("Unexpected error: " + response.status);
            }

        } catch (e) {
            if (status) status.textContent = "";
            alert("Network / server error. Check console.");
            console.error(e);
        } finally {
            saveBtn.disabled = false;
        }
    });
}