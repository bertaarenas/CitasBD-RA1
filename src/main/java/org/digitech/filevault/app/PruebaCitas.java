package org.digitech.filevault.app;
import org.digitech.filevault.dao.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PruebaCitas {

    public static void main(String[] args) {

        try (Connection conn = ConexionBD.conectar()) {

            String sqlInsert = "INSERT INTO citas (id_paciente, id_medico, fecha, hora, motivo) "
                    + "VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps1 = conn.prepareStatement(sqlInsert);
            ps1.setInt(1, 1);
            ps1.setInt(2, 2);
            ps1.setString(3, "2027-02-10");
            ps1.setString(4, "10:30:00");
            ps1.setString(5, "PRUEBA");

            int filas1 = ps1.executeUpdate();
            System.out.println("Citas insertadas: " + filas1);

            String sqlUpdate = "UPDATE citas SET estado = ? WHERE motivo = ?";

            PreparedStatement ps2 = conn.prepareStatement(sqlUpdate);
            ps2.setString(1, "Confirmada");
            ps2.setString(2, "PRUEBA");

            int filas2 = ps2.executeUpdate();
            System.out.println("Citas modificadas: " + filas2);

            String sqlDelete = "DELETE FROM citas WHERE motivo = ?";

            PreparedStatement ps3 = conn.prepareStatement(sqlDelete);
            ps3.setString(1, "PRUEBA");

            int filas3 = ps3.executeUpdate();
            System.out.println("Citas borradas: " + filas3);

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}