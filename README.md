# School Management System

A PHP and MySQL school management system for CHAHI SEED SECONDARY SCHOOL.

## At a Glance
- Backend: PHP 7+ with MySQLi and prepared statements
- Frontend: Vanilla JavaScript, HTML5, CSS3
- Database: MySQL
- Authentication: Session-based with role control
- Hosting target: XAMPP with Apache and MySQL localhost

## School Details
- School: CHAHI SEED SECONDARY SCHOOL
- Location: Kisoro District, Mount Muhabura, Uganda
- Currency: UGX
- Admin email: mugishaalex541@gmail.com

## Main Entry Points
- `index.php` redirects to `login_new.html`
- Authentication files live in `php/`
- `dashboard.html` is the main post-login interface
- `php/config.php` holds shared helpers and database access
- `init_db.php` creates base tables and the admin account

## Documentation
- [Project Overview](docs/PROJECT_OVERVIEW.md)
- [Features](docs/FEATURES.md)
- [Architecture](docs/ARCHITECTURE.md)
- [Database](docs/DATABASE.md)
- [API Reference](docs/API_REFERENCE.md)
- [Setup Guide](docs/SETUP.md)
- [Roadmap](docs/ROADMAP.md)

## Current Feature Areas
- Students and teachers
- Grades and reports
- Forums and learning resources
- Library and finance
- Feedback and contact sections

## Working Pattern
1. Add backend endpoint in `php/`
2. Add or update UI section in the dashboard
3. Protect access with frontend role checks and backend session checks
4. Test the endpoint directly in the browser

## Notes
- Tables are created automatically with `CREATE TABLE IF NOT EXISTS`
- Admin and user roles are handled through sessions
- The dashboard uses a blue gradient visual theme
