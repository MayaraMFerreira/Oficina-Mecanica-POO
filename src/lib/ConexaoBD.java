package lib;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBD {

    private static final String URL =
            System.getenv("DB_URL");

    private static final String usuario =
            System.getenv("DB_USER");

    private static final String senha =
            System.getenv("DB_PASSWORD");

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, usuario, senha);
    }
}