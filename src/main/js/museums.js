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
