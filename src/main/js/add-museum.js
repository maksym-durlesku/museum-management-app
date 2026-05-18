import "../scss/add.scss";
import axios from "axios";
import validator from "validator";
import { csrfHeaderName, csrfToken } from "./lib/csrf.js";

const addMuseumForm = document.querySelector("#add-museum-form");

if (addMuseumForm) {
  addMuseumForm.addEventListener("submit", async (e) => {
    e.preventDefault();

    const name = document.querySelector("#name")?.value ?? "";
    const location = document.querySelector("#location")?.value ?? "";
    const establishedDate = document.querySelector("#establishedDate")?.value || null;
    const visitorCapacity = Number(
      document.querySelector("#visitorCapacity")?.value,
    );
    const rating = Number(document.querySelector("#rating")?.value);
    const type = document.querySelector("#type")?.value || null;
    const isPublic = document.querySelector("#isPublic")?.checked ?? false;
    const imageFileName = document
      .querySelector("#imageFileName")
      .value.trim();

    const exhibitSelect = document.querySelector("#exhibitIds");

    const exhibitIds = exhibitSelect
      ? Array.from(exhibitSelect.selectedOptions).map((o) => Number(o.value))
      : [];

    if (validator.isEmpty(name.trim())) {
      alert("Museum name is required");
      return;
    }

    if (validator.isEmpty(location.trim())) {
      alert("Location is required");
      return;
    }

    if (
      !validator.isFloat(String(rating), {
        min: 0,
        max: 5,
      })
    ) {
      alert("Rating must be between 0 and 5");
      return;
    }

    if (
      !validator.isInt(String(visitorCapacity), {
        min: 1,
      })
    ) {
      alert("Capacity must be greater than 0");
      return;
    }

    const jsonObj = {
      name,
      location,
      establishedDate,
      visitorCapacity,
      rating,
      type,
      isPublic,
      imageFileName,
      exhibitIds,
    };

    try {
      const response = await axios.post(
        "/api/museums",
        jsonObj,
        {
          headers: {
            "Accept": "application/json",
            "Content-Type": "application/json",
            [csrfHeaderName]: csrfToken,
          },
        },
      );

      const created = response.data;

      alert("The museum has been created. ID: " + created.id);

      const result = document.querySelector("#created-result");

      if (result) {
        result.classList.remove("d-none");

        result.innerHTML = `
          Created museum: <b>${escapeHtml(created.name)}</b> (ID: ${created.id})
          <br>
          <a href="/museums/${created.id}">Open details</a>
        `;
      }

      addMuseumForm.reset();
    } catch (err) {
      console.error(err);

      if (err.response?.status === 400) {
        alert("Bad request: validation failed. Check inputs.");
      } else {
        alert("Network/server error.");
      }
    }
  });
}

function escapeHtml(str) {
  return String(str)
    .replaceAll("&", "&amp;")
    .replaceAll("<", "&lt;")
    .replaceAll(">", "&gt;")
    .replaceAll("\"", "&quot;")
    .replaceAll("'", "&#039;");
}
