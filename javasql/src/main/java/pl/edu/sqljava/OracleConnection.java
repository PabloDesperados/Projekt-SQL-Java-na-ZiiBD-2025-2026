package pl.edu.sqljava;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

@Component
public class OracleConnection {
    private static DataSource ds;

    @Autowired
    public OracleConnection(DataSource dataSource) {
        OracleConnection.ds = dataSource;
    }

    public static Connection getConnection() throws SQLException {
        if (ds == null) throw new SQLException("DataSource not initialized");
        return ds.getConnection();
    }
}
