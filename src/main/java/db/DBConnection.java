package db;
//JDBC's DriverManager to establish a fresh MySQL connection each time getConnection() is called
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    /*jdbc:mysql:// → using MySQL database via JDBC driver
      localhost:3306 → DB is running on your own machine at port 3306
      timesplit_db → the name of your database
      useSSL=false → don't use SSL encryption (local dev, so not needed)
      allowPublicKeyRetrieval=true → allows fetching MySQL's public key for auth
      serverTimezone=UTC → avoids timezone mismatch errors */
    private static final String URL = "jdbc:mysql://localhost:3306/timesplit_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "root";//root is the default admin user.
    private static final String PASSWORD = "amruta123AL"; //password

    // Give a FRESH connection every time (no caching)
    /*DBConnection.getConnection() without creating an object
     throws SQLException — honestly declares that this method might throw a DB error, so the caller must handle it
     DriverManager.getConnection(...) — actually opens and returns a fresh, live connection to MySQL every single time */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}