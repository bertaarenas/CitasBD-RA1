package org.digitech.filevault.app;
import org.digitech.filevault.dao.ConexionBD;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

public class LlamadaProcedimiento {

    public static void main(String[] args) {


        String llamada = "{call contar_citas_medico_mes(?, ?, ?, ?)}";

        try (Connection conn = ConexionBD.conectar();
             CallableStatement cs = conn.prepareCall(llamada)) {

            cs.setInt(1, 1);
            cs.setInt(2, 1);
            cs.setInt(3, 2027);
            cs.registerOutParameter(4, Types.INTEGER);  

            cs.execute();

            int total = cs.getInt(4);
            System.out.println("Citas del medico 1 en enero de 2027: " + total);

        } catch (SQLException e) {
            System.err.println("Error en procedimiento: " + e.getMessage());
        }
    }
}