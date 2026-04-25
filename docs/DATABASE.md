# Database

## Database Engine
- MySQL
- Accessed through PHP MySQLi prepared statements

## Main Tables
- users
- students
- teachers
- grades
- forums
- forum_threads
- forum_replies
- library_books
- learning_resources
- student_fees
- payments
- feedback

## Database Behavior
- Tables are created automatically when an endpoint is first accessed
- The project relies on `CREATE TABLE IF NOT EXISTS` for lightweight setup
- Passwords are stored with bcrypt hashing

## Important Data Rules
- Keep user roles consistent with the session system
- Sanitize input before writing to the database
- Use prepared statements for all queries

## Configuration Helper
Shared connection and helper functions are provided by `php/config.php`.
