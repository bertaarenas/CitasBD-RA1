package org.digitech.filevault.app;
import org.digitech.filevault.dao.ConexionBD;
import java.sql.Connection;
import java.sql.SQLException;

public class PruebaConexion {

    public static void main(String[] args) {

        try (Connection conn = ConexionBD.conectar()) {

            System.out.println("Conexion correcta.");

        } catch (SQLException e) {
            System.err.println("Error de conexion: " + e.getMessage());
        }
    }
}