# Getting Started

Follow the instructions below to complete the application setup before running.

## Database Setup

1. On MySQL Workbench or any MySQL-compatible database management platform, create a new database schema named `registration_db`. Make sure that the database is empty and the connection is open.
2. Back to the project folder, at the root, create a file named `.env`, then copy and paste the content of `.env.example` to it. In `.env`, modify the values of the key-value pairs according to the preferred setup. E.g., if the MySQL port number on a device is set to 3307, then the port number value in `.env` (defaults to 3306) may be adjusted to 3307. **Important:** do not modify `.env.example`.

### Application Test Run

Open the `RegistrationApplication.java` file located in `src\main\java\com\wawa\registration\`. On VS Code, a `Run` text button should appear above the `main` method if `Extension Pack for Java` extension is installed. Click the button to run the application. If the application is running, check if the `registration_db` database is populated with tables and table data. Some tables include `students`, `events`, and `registrations`.

## Troubleshooting

Check if the database connection is open and the key-value pairs in `.env` match the configuration setup. If an error occurs and the database is non-empty, identify and resolve the problem first, then delete the database and create a new one with the same name to remove potential corrupted data. Run the application again to repopulate the new database with tables and table data.
