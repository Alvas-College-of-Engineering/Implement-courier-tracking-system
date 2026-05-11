import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DatabaseConnection {

    private static final String DATABASE_URL = "jdbc:mysql://localhost:3306/courier_system";
    private static final String DATABASE_USER = "root";
    private static final String DATABASE_PASSWORD = "";
    private static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";

    public static Connection getConnection() {

        Connection con = null;

        try {

            Class.forName(JDBC_DRIVER);

            con = DriverManager.getConnection(
                DATABASE_URL,
                DATABASE_USER,
                DATABASE_PASSWORD
            );

            System.out.println("✓ Database Connected Successfully!");

        } catch (ClassNotFoundException e) {
            System.out.println("✗ MySQL JDBC Driver not found!");
            System.out.println("Please download MySQL Connector/J and add it to your classpath");
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("✗ Database Connection Failed!");
            e.printStackTrace();
        }

        return con;
    }

    // Create database and tables if they don't exist
    public static void initializeDatabase() {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306",
                DATABASE_USER,
                DATABASE_PASSWORD
            );

            Statement stmt = con.createStatement();

            // Create database
            stmt.execute("CREATE DATABASE IF NOT EXISTS courier_system");

            // Use database
            stmt.execute("USE courier_system");

            // Create courier table
            String createTableQuery = "CREATE TABLE IF NOT EXISTS courier (" +
                    "tracking_id VARCHAR(20) PRIMARY KEY," +
                    "sender_name VARCHAR(50)," +
                    "receiver_name VARCHAR(50)," +
                    "source_location VARCHAR(50)," +
                    "destination_location VARCHAR(50)," +
                    "current_location VARCHAR(50)," +
                    "status VARCHAR(30)," +
                    "progress INT," +
                    "created_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                    "updated_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP" +
                    ")";

            stmt.execute(createTableQuery);

            System.out.println("✓ Database and tables initialized successfully!");

            stmt.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Note: Database initialization requires MySQL to be running");
            e.printStackTrace();
        }
    }
}
