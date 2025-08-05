# SQLite Database Setup for Parking Management System

## Overview

This document describes the SQLite database integration for the Parking Management System. SQLite was chosen for its simplicity, file-based nature, and zero-configuration requirements, making it ideal for this application.

## Database Structure

The database consists of a single table:

### parking_records

Stores information about parking activities:

| Column | Type | Description |
|--------|------|-------------|
| id | INTEGER | Primary key, auto-incremented |
| license_plate | TEXT | Vehicle license plate |
| floor_number | INTEGER | Parking floor number |
| spot_id | TEXT | Parking spot identifier |
| parked_at | TIMESTAMP | When the vehicle was parked |
| unparked_at | TIMESTAMP | When the vehicle was unparked (null if still parked) |
| total_parking_time | INTEGER | Duration in seconds |
| parking_fee | REAL | Calculated parking fee |
| created_at | TIMESTAMP | Record creation timestamp |

## Implementation Details

### Database Connection

The `DatabaseConnection` class manages the SQLite connection using the Singleton pattern:

- Creates a new database file if it doesn't exist
- Establishes and maintains a connection to the database
- Creates necessary tables on first run
- Provides methods to access the connection and close it properly

### Data Access Objects (DAO)

The system uses the DAO pattern to abstract database operations:

- `ParkingRecordDAO`: Interface defining operations for parking records
- `ParkingRecordDAOImpl`: Implementation of the interface for SQLite

### Integration with Service Layer

The `ParkingManagementService` integrates with the database through the DAO:

- When a vehicle is parked, a record is saved to the database
- When a vehicle is unparked, the corresponding record is updated
- The service can retrieve parking records for reporting and analysis
- The system can operate in memory-only mode if the database is unavailable

## Setup Instructions

1. The SQLite JDBC driver is included in the `lib` directory
2. No additional configuration is needed - the database file will be created automatically
3. The database file `parking_system.db` will be created in the application's root directory

## Fallback Mechanism

If the database connection fails for any reason:

1. The system will log an error message
2. It will continue to operate in memory-only mode
3. All parking operations will still work, but data will not be persisted

## Maintenance

To backup the database:

1. Simply copy the `parking_system.db` file
2. The file can be opened with any SQLite browser for inspection

To reset the database:

1. Stop the application
2. Delete the `parking_system.db` file
3. Restart the application (a new database will be created)