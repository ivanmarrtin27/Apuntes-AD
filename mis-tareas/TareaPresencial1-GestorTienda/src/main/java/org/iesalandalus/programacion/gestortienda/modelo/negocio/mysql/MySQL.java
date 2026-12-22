package org.iesalandalus.programacion.gestortienda.modelo.negocio.mysql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MySQL {

    private static final String HOST = "32.200.144.72:3306";
    private static final String BBDD = "compras";
    private static final String USUARIO = "root";
    private static final String CONTRASENA = "root";

    private static Connection conexion = null;

    private MySQL() {
    }

    public static Connection establecerConexion() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                return conexion;
            }
        } catch (SQLException e) {
            conexion = null;
        }

        try {
            conexion = DriverManager.getConnection(
                    "jdbc:mysql://" + HOST + "/" + BBDD
                            + "?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC",
                    USUARIO,
                    CONTRASENA);
            System.out.println("Conexión a la base de datos realizada correctamente");
        } catch (SQLException e) {
            conexion = null;
            System.out.println("ERROR MySQL: " + e.toString());
        }
        return conexion;
    }

    public static void cerrarConexion() {
        try {
            if (conexion != null) {
                conexion.close();
                conexion = null;
                System.out.println("Conexión a la base de datos cerrada correctamente");
            }
        } catch (SQLException e) {
            System.out.println("ERROR MySQL: " + e.toString());
        }
    }
}
