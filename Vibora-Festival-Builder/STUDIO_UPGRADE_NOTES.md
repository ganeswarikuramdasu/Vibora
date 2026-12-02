# Vibora Studio 2.0 — release notes

## Implemented in this package
- Rebuilt organizer dashboard shell with persistent sidebar and compact workspace header.
- Removed oversized promotional hero from organizer dashboard.
- Compact responsive website cards with existing real website records and functional manage/edit/preview links.
- Search and publication-status filters for organizer-owned websites.
- Updated website management screen to use the same professional shell and retained existing forms for activities, check-in, announcements, venue points and manual crowd reports.
- Preserved existing public landing pages, four template families, template previews, visual builder and Super Admin pages from the supplied project baseline.

## Not implemented or independently verified
- AI website generation requires a provider integration, validated schema, usage controls and API credentials; no live AI generation is claimed.
- Existing builder is section-based, not a full freeform drag-and-drop editor.
- Automatic computer-vision crowd estimation is not implemented.
- No end-to-end Spring Boot runtime verification in this environment; test on localhost before deployment.
- Existing templates should be visually reviewed individually; this release does not claim forty bespoke layouts.

## Run
Use the project README and Maven with Java as specified in pom.xml. Run locally, log in as an organizer, open /dashboard, then test create/edit/manage/publish and visitor access.
