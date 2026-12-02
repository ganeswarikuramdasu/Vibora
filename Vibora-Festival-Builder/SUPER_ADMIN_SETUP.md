# Vibora Super Admin setup

This release adds a separate role-protected `/admin` dashboard.

Set `VIBORA_ADMIN_EMAIL` and `VIBORA_ADMIN_PASSWORD` as environment variables **before the first startup**. Password must contain at least 12 characters. The server creates the Super Admin only if the email is not already registered. It never upgrades a public account to admin. Do not commit secrets to the repository.

Windows PowerShell example (replace placeholders):
```powershell
$env:VIBORA_ADMIN_EMAIL="admin@example.com"
$env:VIBORA_ADMIN_PASSWORD="REPLACE_WITH_A_LONG_RANDOM_SECRET"
./mvnw spring-boot:run
```
If Maven wrapper is absent, run `mvn spring-boot:run` with Maven installed.

Visit `/login`, sign in using the configured Super Admin account, and open `/admin`. Organizers still use `/dashboard`; visitors use published `/site/{slug}` pages.

## Included
- Role-protected Super Admin dashboard, platform counts, account suspension/restoration, website moderation.
- Admin account provisioning through environment variables, never public registration.
- Suspended accounts cannot log in; moderated websites are excluded from discovery and public website access.
- Existing organizer studio, templates, public visitor sites, registration, and tickets remain in place.

## Still needed for production
- Audit logging and admin MFA, CSRF/security regression tests, stronger rate limiting, verified deployment.
- Template editing controls, full website analytics, AI crowd monitoring, comprehensive privacy workflows.
- Existing logged-in suspended sessions should be invalidated in a production session store.
