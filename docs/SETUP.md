# Setup Guide

## Local Requirements
- XAMPP or a similar PHP and MySQL stack
- PHP 7 or later
- MySQL database access
- Android Studio for running the mobile app version
- JDK 17
- Android SDK Platform 34 and Build Tools

## VS Code Extensions
If you open the project in VS Code, these are optional and helpful:
- Kotlin
- Gradle for Java
- Android iOS Emulator support if you use remote Android tooling

You do not need a Flutter extension for this current Android project unless you decide to convert it to Flutter later.

## Basic Setup Steps
1. Place the project inside your web root, such as `htdocs`.
2. Create the MySQL database used by the project.
3. Update database credentials in `php/config.php` if needed.
4. Open `init_db.php` once to create the base tables and admin account.
5. Visit `index.php` in the browser and sign in.

## Android Studio Run Steps
1. Open the `g:\project idea` folder in Android Studio.
2. Let Gradle sync finish.
3. Choose an emulator or connect an Android phone with USB debugging enabled.
4. Click Run to install and launch the app.

## Default Workflow
- Login
- Open dashboard
- Use the relevant module
- Verify data through its endpoint if needed

## Troubleshooting
- Check `php/config.php` for connection settings
- Confirm Apache and MySQL are running in XAMPP
- Make sure session support is enabled in PHP
- Test endpoints directly in the browser to isolate issues
