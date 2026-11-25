package org.digitech.filevault.dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL =
            "jdbc:mysql://localhost:3306/citas_bd?useSSL=false&serverTimezone=UTC";

    private static final String USUARIO = "root";
    private static final String CLAVE = "";   // vacía en XAMPP

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
}