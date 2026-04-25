# Architecture

## High-Level Layout
- `index.php` acts as the public entry point
- Authentication routes are handled in `php/login.php`, `php/register.php`, and `php/logout.php`
- Shared configuration and helper logic live in `php/config.php`
- `dashboard.html` contains the main role-based interface
- Feature modules are exposed as REST-style PHP endpoints

## Request Flow
1. User opens the site through `index.php`
2. The app redirects to the login screen if needed
3. After login, the session stores user identity and role
4. Dashboard sections load data from the relevant endpoint
5. Backend checks session state before returning protected data

## Access Control
Frontend and backend protection are both used.
- Frontend hides UI elements the user should not see
- Backend enforces `requireLogin()` and role checks

## Modular Endpoint Pattern
Each domain is separated into its own file, such as:
- `students.php`
- `teachers.php`
- `grades.php`
- `forums.php`
- `library.php`
- `finance.php`
- `feedback.php`

This keeps the application easier to extend and test.
