package net.elpuig.prac4a.basededatos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexBD {
    private static final String DEFAULT_URL = "jdbc:mysql://10.127.168.128:3306/dbmensajes?serverTimezone=UTC";
    private static final String USER = "daw2";
    private static final String PASSWORD = "secreto";

    public ConexBD() {
    }

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException(e.getMessage(), e);
        }
        return DriverManager.getConnection(DEFAULT_URL, USER, PASSWORD);
    }
}
