import "../scss/museums.scss";
import axios from "axios";
import { csrfHeaderName, csrfToken } from "./lib/csrf.js";

const removeButtons = document.querySelectorAll(".remove-museum-button");

removeButtons.forEach(button => {
  const museumId = button.getAttribute("data-museum-id");

  button.addEventListener("click", async (event) => {
    event.preventDefault();
    event.stopPropagation();

    if (
      !confirm(
        "Are you sure you want to delete this museum?",
      )
    ) {
      return;
    }

    try {
      await axios.delete(
        `/api/museums/${museumId}`,
        {
          headers: {
            "Accept": "application/json",
            [csrfHeaderName]: csrfToken,
          },
        },
      );

      document
        .querySelector(`#museum-${museumId}`)
        ?.remove();
    } catch (e) {
      if (e.response?.status === 404) {
        alert("Museum not found (already deleted).");

        document
          .querySelector(`#museum-${museumId}`)
          ?.remove();
      } else if (e.response?.status === 403) {
        alert(
          "You must be logged in to delete a museum.",
        );
      } else {
        alert("Error deleting museum");
      }

      console.error(e);
    }
  });
});

const searchInput = document.querySelector("#museum-search");
const museumsContainer = document.querySelector("#museums-container");

if (searchInput && museumsContainer) {

  searchInput.addEventListener("input", async (e) => {

    const text = e.target.value.trim();

    try {

      museumsContainer.innerHTML =
          `<p class="text-muted">Loading, please wait...</p>`;

      const response = await axios.get(
          `/api/museums/search?text=${text}`,
      );

      const museums = response.data;

      let html = `
        <div class="col-12">
          <p class="text-muted">
            Found ${museums.length} museums
          </p>
        </div>
      `;

      museums.forEach(museum => {

        const imageHtml = museum.imageFileName
            ? `
              <img
                src="${
                museum.imageFileName.startsWith("http")
                    ? museum.imageFileName
                    : `/images/museums/${museum.imageFileName}`
            }"
                class="w-100 h-100"
                alt="${museum.name}"
              >
            `
            : "";

        html += `
          <div class="col-12 col-md-6 col-lg-3">

            <div class="card museum-card h-100">

              <a
                href="/museums/${museum.id}"
                class="text-decoration-none d-block h-100"
              >

                <div class="museum-thumb">

                  ${imageHtml}

                  <div class="museum-rating">
                    <span class="badge text-bg-light">
                      ★ ${museum.rating}
                    </span>
                  </div>

                </div>

                <div class="card-body">

                  <h6 class="fw-bold mb-1 text-body">
                    ${museum.name}
                  </h6>

                  <div class="muted small">
                    ${museum.location}
                  </div>

                </div>

                <div class="card-footer bg-transparent border-0 pt-0 pb-2 px-3">
                  <span class="btn btn-sm btn-dark w-100">
                    Open details
                  </span>
                </div>

              </a>

            </div>

          </div>
        `;
      });

      museumsContainer.innerHTML = html;

    } catch (e) {
      console.error(e);

      museumsContainer.innerHTML = `
        <p class="text-danger">
          Error while searching museums
        </p>
      `;
    }
  });
}