package org.iesalandalus.programacion.gestortienda;

import java.sql.Connection;

import org.iesalandalus.programacion.gestortienda.modelo.dominio.ResultadoDetCompra;
import org.iesalandalus.programacion.gestortienda.modelo.negocio.mysql.Clientes;
import org.iesalandalus.programacion.gestortienda.modelo.negocio.mysql.DetCompras;
import org.iesalandalus.programacion.gestortienda.modelo.negocio.mysql.MySQL;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Prueba de conexión MySQL ===");
        Connection conexion = MySQL.establecerConexion();
        if (conexion == null) {
            System.out.println("RESULTADO: Conexión FALLIDA");
            return;
        }
        System.out.println("RESULTADO: Conexión OK");

        try {
            System.out.println("--- Ejercicio 3 ---");
            Clientes.actualizarNumCompras(1);

            System.out.println("--- Ejercicio 4 ---");
            ResultadoDetCompra resultado = DetCompras.añadir(1001, 105, 1);
            if (resultado != null) {
                System.out.println("OK ejercicio 4: " + resultado);
            } else {
                System.out.println("Inserción no realizada (si el detalle ya existía de una ejecución anterior, es normal)");
            }

            System.out.println("--- Ejercicio 4 (errores esperados) ---");
            DetCompras.añadir(1008, 305, 0);
            DetCompras.añadir(9999, 305, 1);
            DetCompras.añadir(1008, 9999, 1);
            DetCompras.añadir(1008, 305, 1);
            DetCompras.añadir(1008, 303, 999);

            System.out.println("--- Listado de clientes ---");
            System.out.flush();
            Clientes.listadoClientes();

            System.out.println("--- Ejercicio 6 ---");
            Clientes.convierteAXml();
        } catch (RuntimeException e) {
            System.out.println("ERROR inesperado: " + e.getMessage());
            e.printStackTrace(System.out);
        } finally {
            MySQL.cerrarConexion();
            System.out.println("=== Fin de la prueba ===");
        }
    }
}
