# Vibora visual builder update

- Replaced failing `eventform.html` with a fresh Thymeleaf form and live visual preview.
- Organizer can start blank or select any of 40 designs; edit title, branding, description, cover, accent, and section ordering.
- Builder sections are stored in `Festival.builderConfig` and selected custom informational sections render publicly.
- Operational modules (registration, crowd, tickets, maps) remain managed by the existing organizer studio.
- This is a section-based visual builder, not a pixel-level drag-and-drop editor.
- AI generation is NOT implemented: it needs an AI provider, secure API configuration, structured output validation, quotas and billing.
- Maven runtime and browser end-to-end tests were not run.
