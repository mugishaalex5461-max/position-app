# API Reference

All feature endpoints live in the `php/` folder and use an `action` parameter.

## Common Pattern
Example:
- `php/students.php?action=list`
- `php/teachers.php?action=list`
- `php/grades.php?action=list`

## Feature Endpoints
- `php/students.php`
- `php/teachers.php`
- `php/grades.php`
- `php/forums.php`
- `php/library.php`
- `php/finance.php`
- `php/feedback.php`

## Typical Actions
- list or get data
- create or submit records
- update records
- delete records where allowed
- fetch summaries and dashboard data

## Security Expectations
- Login required for protected endpoints
- Admin-only routes must verify role before returning sensitive data
- Inputs must be sanitized before database use
