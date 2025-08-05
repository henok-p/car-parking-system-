package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import java.io.File;

public final class DatabaseConnection {
    private static final String DB_FILE = "parking_system.db";
    private static final String DB_URL = "jdbc:sqlite:" + DB_FILE;
    private static DatabaseConnection instance;
    private Connection connection;
    
    private DatabaseConnection() {
        try {
            // Ensure the SQLite JDBC driver is loaded
            Class.forName("org.sqlite.JDBC");
            
            // Create database directory if it doesn't exist
            File dbFile = new File(DB_FILE);
            if (!dbFile.exists()) {
                initializeDatabase();
            } else {
                // Connect to existing database
                connection = DriverManager.getConnection(DB_URL);
                System.out.println("✓ Connected to existing SQLite database: " + DB_FILE);
            }
        } catch (ClassNotFoundException e) {
            System.err.println("SQLite JDBC driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("Database connection error: " + e.getMessage());
        }
    }
    
    /**
     * Gets the singleton instance of the database connection.
     * @return The database connection instance
     */
    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }
    
    /**
     * Gets the active database connection.
     * @return The database connection
     */
    public Connection getConnection() {
        return connection;
    }
    
    /**
     * Initializes the database by creating necessary tables.
     */
    private void initializeDatabase() {
        try {
            // Create a new database connection
            connection = DriverManager.getConnection(DB_URL);
            System.out.println("✓ Created new SQLite database: " + DB_FILE);
            
            // Create tables
            createParkingRecordsTable();
            
        } catch (SQLException e) {
            System.err.println("Database initialization error: " + e.getMessage());
        }
    }
    
    /**
     * Creates the parking_records table if it doesn't exist.
     * @throws SQLException If a database access error occurs
     */
    private void createParkingRecordsTable() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS parking_records (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "license_plate TEXT NOT NULL, " +
                "floor_number INTEGER NOT NULL, " +
                "spot_id TEXT NOT NULL, " +
                "parked_at TIMESTAMP NOT NULL, " +
                "unparked_at TIMESTAMP, " +
                "total_parking_time INTEGER, " +
                "parking_fee DECIMAL(10,2), " +
                "created_at TIMESTAMP NOT NULL" +
                ");";
        
        try (Statement statement = connection.createStatement()) {
            statement.execute(sql);
            System.out.println("✓ Created parking_records table");
        }
    }
    
    /**
     * Closes the database connection.
     */
    public void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("✓ Database connection closed");
            } catch (SQLException e) {
                System.err.println("Error closing database connection: " + e.getMessage());
            }
        }
    }
}