# Vibora — visitor-first festival website builder

Run: `mvn clean spring-boot:run` then visit http://localhost:8080.

## Working MVP
- Organizers create accounts, choose one of four templates, customize and publish branded event websites.
- Everyone can browse published event websites and activity schedules without an account.
- Visitors register for activities using name and email without signing in; a private unguessable link shows their QR ticket.
- Organizers can check in guest ticket codes and manage announcements and activities.
- Organizers can protect individual livestream links with a shared access code; no visitor login required.

## Limitations / security
- This is a local MVP, not a production-ready ticketing or streaming platform. Guest registration is not email-verified, and capacity checks are not concurrency-safe at high traffic.
- A protected livestream redirects to the configured external URL after code validation. Anyone who learns that destination URL can share it. For real paywalled streams, use short-lived signed playback URLs and a streaming provider enforcing access.
- QR ticket URLs are bearer secrets: anyone possessing the URL can view that pass. Send passes through a verified email delivery workflow before production use.
- Existing registered-attendee accounts and legacy tickets are still supported for compatibility; new visitors do not need accounts.
- H2 database persists locally in the `data` folder. Set up PostgreSQL and proper secret management for deployment.


## Added organizer tools
- Venue wayfinding: organizers add stages, entrances, parking, food, restrooms and first aid points, with optional approved Google Maps/OpenStreetMap links. Visitors see these on their published event website without logging in.
- Crowd updates: organizers manually publish crowd levels by zone and guidance. This is **not AI-based camera crowd detection**, not real-time sensing, and must not be used as a life-safety system.
- These additions do not alter the selected red/pink/electric-blue Vibora festival artwork or the customer template selection.

## Product architecture
Organizers log in to Vibora to select and configure a template, publish their branded website at `/site/{slug}`, and manage its optional modules. Visitors go directly to that published website; they do not need Vibora accounts to browse, register, receive guest QR tickets or enter a livestream access code. Livestream codes only gate the redirect; third-party stream URLs require their own provider-side protections.


## November 2026 update
- One fixed festival background photograph on homepage, with continuous translucent overlays while scrolling.
- Homepage clearly describes website building, event operations, crowd status, maps, guest registrations and livestream access.
- /templates has 4 categories with 10 selectable designs each; /templates/preview?design=concert-03 previews a design.
- Selecting Use this design preselects the template in the organizer editor (organizer login required).
- /explore shows only actual published event websites from the database, no fake seeded events.
- The 40 design variants share the same website component structure and vary their hero color/layout; they are not 40 completely independent page implementations.
- Crowd status is manual; venue map is a list of organizer-defined places and links; no automatic AI crowd tracking or custom interactive map editor.
