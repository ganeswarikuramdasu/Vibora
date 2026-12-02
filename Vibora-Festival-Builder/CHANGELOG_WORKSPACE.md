# Vibora workspace refinement

- Website workspace sidebar now switches between overview, activities, registrations, venue/crowd and announcements without scrolling through all sections.
- Announcement form is moved into Announcements at runtime.
- Public website footer uses a full-width, responsive, non-clipped layout.
- Gallery category labels are more descriptive; internal template IDs remain unchanged for database compatibility.
- Template gallery uses color-first placeholders instead of remote Unsplash photos.

## Remaining limitation
The template preview and published microsite still use separate renderers. Pixel-perfect preview parity requires a shared renderer and has NOT been completed in this package.

## Test
Run Spring Boot; open an existing website management page and click each sidebar item. Check the footer at desktop and mobile widths. Test publishing and public pages after changing templates.
