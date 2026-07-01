/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author USUARIO
 */
public class ConexionBD {
     private static final String URL =
            "jdbc:sqlserver://DESKTOP-03TFH6I:1433;"
            + "databaseName=MinimarketDB;"
            + "encrypt=true;"
            + "trustServerCertificate=true;";

    private static final String USUARIO = "sa";
    private static final String PASSWORD = "12345678";

    public static Connection conectar() {
        try {
            Connection cn = DriverManager.getConnection(URL, USUARIO, PASSWORD);
            System.out.println("Conexión exitosa");
            return cn;
        } catch (SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
            return null;
        }
    }
    public static void cerrar(Connection cn) {
        try {
            if (cn != null && !cn.isClosed()) {
                cn.close();
            }
        } catch (SQLException e) {
            System.out.println("Error al cerrar conexión: " + e.getMessage());
        }
    }
}
