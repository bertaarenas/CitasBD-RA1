package org.digitech.filevault.app;
import org.digitech.filevault.dao.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class PruebaTransaccion {

    public static void main(String[] args) {

        try (Connection conn = ConexionBD.conectar()) {

            conn.setAutoCommit(false);

            try {
                String sql = "INSERT INTO citas (id_paciente, id_medico, fecha, hora, motivo) " + "VALUES (?, ?, ?, ?, ?)";

                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setInt(1, 1);
                ps.setInt(2, 1);
                ps.setString(3, "2027-03-05");
                ps.setString(4, "09:00:00");
                ps.setString(5, "TRANSACCION");
                ps.executeUpdate();

                // if (true) throw new SQLException("Fallo simulado");

                conn.commit();
                System.out.println("Cita guardada con commit");

            } catch (SQLException ex) {
                conn.rollback();
                System.out.println("Transaccion cancelada con rollback: " + ex.getMessage());
            }

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}