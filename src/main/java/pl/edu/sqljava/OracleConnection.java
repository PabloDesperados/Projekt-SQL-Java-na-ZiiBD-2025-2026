package main.java.pl.edu.sqljava;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Simple Database connection helper modeled after the colleague's example.
 * Keeps constants for host/port/sid/user/password and exposes getConnection() and checkConnection().
 */
public class OracleConnection {
    // 1. ADRES BAZY (Host)
    private static final String HOST = "155.158.112.45";

    // 2. PORT - 1521 is standard for Oracle
    private static final String PORT = "1521";

    // 3. NAZWA BAZY (SID)
    private static final String SID = "oltpstud";

    // 4. LOGIN I HASŁO
    // Use the credentials you provided earlier; adjust if needed.
    private static final String USER = "ziibd28";
    private static final String PASSWORD = "haslo2025";

    public static Connection getConnection() throws SQLException {
        // DLA SID: jdbc:oracle:thin:@host:port:SID
        String url = "jdbc:oracle:thin:@" + HOST + ":" + PORT + ":" + SID;

        // Ensure driver is available (will throw ClassNotFoundException wrapped in SQLException)
        try {
            Class.forName("oracle.jdbc.OracleDriver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Oracle JDBC driver not found on classpath. Ensure ojdbc jar is available.", e);
        }

        return DriverManager.getConnection(url, USER, PASSWORD);
    }

    public static String checkConnection() {
        try (Connection conn = getConnection()) {
            return "OK";
        } catch (SQLException e) {
            return "Błąd połączenia: " + e.getMessage() + "\nErrorCode: " + e.getErrorCode();
        }
    }
}
