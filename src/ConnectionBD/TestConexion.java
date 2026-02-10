/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ConnectionBD;
import java.sql.Connection;

/**
 *
 * @author usuario
 */
public class TestConexion {
    public static void main(String[] args) {
        Connection conn = ConexionBD.obtenerConexion();
        ConexionBD.cerrarConexion(conn);
    }
}
