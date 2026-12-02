# Vibora Studio — website-first workflow

## Implemented in this update
- Redesigned signed-in organizer dashboard in professional midnight-blue styling.
- Changed primary action from creating an event to creating a website.
- Organizer can browse the existing 40 public template previews before creating a website.
- Each created website appears as a card with Manage website, Edit design and Visitor view actions.
- Unified management studio exposes the existing modules for activities, ticket check-in, announcements, venue locations, crowd updates and optional livestream links.
- Saving website branding and publish settings now redirects back to the website's admin management studio.
- Public website remains separate at `/site/{slug}` and retains the chosen template family styling and guest registration functionality.

## Important limitations / not yet implemented
- The underlying `Festival` database entity still represents a website and its event. It is **not yet** a full multi-event Website -> Event relational model.
- 40 template keys exist, but public rendering still shares base page structure and varies mainly by styling. A fully independent 40-layout builder is future work.
- Registrations are still per activity, not a configurable form builder. No detailed registration analytics dashboard yet.
- Crowd updates are manual, not camera/AI-based. Venue points use external map URLs, not a custom indoor navigation engine.
- Publishing is a checkbox on the website editor; no separate versioned draft/publish system.
- No Maven/browser integration test was run in this environment. Validate before production deployment.

## Run
Install Java 17+ and Maven, then `mvn spring-boot:run` from this directory. See README.md for environment settings.
