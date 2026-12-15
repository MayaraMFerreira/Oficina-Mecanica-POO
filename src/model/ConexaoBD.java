package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBD {
    private static final String URL = "jdbc:mysql://localhost:3306/estudos";
    private static final String usuario = "workbench";
    private static final String senha = "***REMOVIDO***";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, usuario, senha);
    }
}