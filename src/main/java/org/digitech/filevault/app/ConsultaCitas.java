package org.digitech.filevault.app;
import org.digitech.filevault.dao.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ConsultaCitas {

    public static void main(String[] args) {

        String sql = "SELECT c.id_cita, p.nombre, p.apellidos, c.fecha, c.hora, c.estado " + "FROM citas c " + "JOIN pacientes p ON c.id_paciente = p.id_paciente " + "WHERE c.id_medico = ? AND MONTH(c.fecha) = ? AND YEAR(c.fecha) = ?";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, 1);
            ps.setInt(2, 1);
            ps.setInt(3, 2027);

            ResultSet rs = ps.executeQuery();

            System.out.println("Citas del medico 1 en enero de 2027:");

            while (rs.next()) {
                int id = rs.getInt("id_cita");
                String nombre = rs.getString("nombre");
                String apellidos = rs.getString("apellidos");
                String fecha = rs.getString("fecha");
                String hora = rs.getString("hora");
                String estado = rs.getString("estado");

                System.out.println(id + " | " + nombre + " " + apellidos
                        + " | " + fecha + " " + hora + " | " + estado);
            }

            rs.close();

        } catch (SQLException e) {
            System.err.println("Error al consultar: " + e.getMessage());
        }
    }
}