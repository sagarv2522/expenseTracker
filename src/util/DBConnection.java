package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    private static final String URL = "jdbc:sqlite:expenses.db"; // SQLite file

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL);
    }
}
