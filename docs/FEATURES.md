# Features

## Authentication
- Login and registration flow
- Session-based logout
- Role-aware access control

## Administration
- Admin dashboard sections
- User management and school records
- Protected administrative features

## Academic Management
- Students
- Teachers
- Grades
- Reports and analytics
- Minutes and committee-related content

## Communication and Content
- News and events
- Photos and videos
- Reviews and updates
- Contact and feedback

## Learning Resources
- Forums
- Library books
- Web resources
- Learning resource sidebar items

## Finance
- Student fees
- Payments summary
- Fee-related records

## Data Handling Pattern
Most features follow the same approach:
- A PHP endpoint in `php/`
- An `action` query parameter
- JSON responses for frontend consumption
- Auto-created tables when first accessed
