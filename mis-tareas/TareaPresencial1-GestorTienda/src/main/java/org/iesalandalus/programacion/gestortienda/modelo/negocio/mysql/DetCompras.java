package org.iesalandalus.programacion.gestortienda.modelo.negocio.mysql;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.iesalandalus.programacion.gestortienda.modelo.dominio.ResultadoDetCompra;

public class DetCompras {

    private DetCompras() {
    }

    public static ResultadoDetCompra añadir(int numCompra, int codProducto, int unidades) {
        if (unidades <= 0) {
            System.out.println("ERROR: las unidades deben ser mayores que 0");
            return null;
        }

        Connection conexion = MySQL.establecerConexion();
        if (conexion == null) {
            System.out.println("No se pudo establecer la conexión con la base de datos");
            return null;
        }

        boolean autoCommitAnterior = true;
        try {
            autoCommitAnterior = conexion.getAutoCommit();
            conexion.setAutoCommit(false);

            if (!existeCompra(conexion, numCompra)) {
                System.out.println("ERROR: no existe la compra con NUMCOMPRA " + numCompra);
                conexion.rollback();
                return null;
            }

            Integer stockActual = obtenerStockProducto(conexion, codProducto);
            if (stockActual == null) {
                System.out.println("ERROR: no existe el producto con CODPRODUCTO " + codProducto);
                conexion.rollback();
                return null;
            }

            if (stockActual < unidades) {
                System.out.println("ERROR: stock insuficiente. Stock actual=" + stockActual
                        + ", unidades pedidas=" + unidades);
                conexion.rollback();
                return null;
            }

            if (existeDetalle(conexion, numCompra, codProducto)) {
                System.out.println("ERROR: ya existe el detalle para NUMCOMPRA " + numCompra
                        + " y CODPRODUCTO " + codProducto);
                conexion.rollback();
                return null;
            }

            insertarDetalle(conexion, numCompra, codProducto, unidades);
            int stockActualizado = actualizarStock(conexion, codProducto, unidades, stockActual);

            conexion.commit();

            ResultadoDetCompra resultado = new ResultadoDetCompra(numCompra, codProducto, unidades, stockActualizado);
            System.out.println(resultado);
            return resultado;

        } catch (SQLException e) {
            try {
                conexion.rollback();
            } catch (SQLException ex) {
                System.out.println("ERROR MySQL al hacer rollback: " + ex.getMessage());
            }
            if (e.getErrorCode() == 1062) {
                System.out.println("ERROR: clave duplicada (NUMCOMPRA, CODPRODUCTO) ya existe");
            } else if (e.getErrorCode() == 1452) {
                System.out.println("ERROR: violacion de clave foránea: " + e.getMessage());
            } else {
                System.out.println("ERROR MySQL: " + e.getMessage());
            }
            return null;
        } finally {
            try {
                conexion.setAutoCommit(autoCommitAnterior);
            } catch (SQLException e) {
                System.out.println("ERROR MySQL al restaurar autoCommit: " + e.getMessage());
            }
        }
    }

    private static boolean existeCompra(Connection conexion, int numCompra) throws SQLException {
        String sql = "SELECT 1 FROM compras WHERE NUMCOMPRA = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, numCompra);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    private static Integer obtenerStockProducto(Connection conexion, int codProducto) throws SQLException {
        String sql = "SELECT STOCK FROM productos WHERE CODPRODUCTO = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, codProducto);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("STOCK");
                }
                return null;
            }
        }
    }

    private static boolean existeDetalle(Connection conexion, int numCompra, int codProducto) throws SQLException {
        String sql = "SELECT 1 FROM detcompras WHERE NUMCOMPRA = ? AND CODPRODUCTO = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, numCompra);
            ps.setInt(2, codProducto);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    private static void insertarDetalle(Connection conexion, int numCompra, int codProducto, int unidades)
            throws SQLException {
        String sql = "INSERT INTO detcompras (NUMCOMPRA, CODPRODUCTO, UNIDADES) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, numCompra);
            ps.setInt(2, codProducto);
            ps.setInt(3, unidades);
            int filas = ps.executeUpdate();
            if (filas != 1) {
                throw new SQLException("No se insertó el detalle de compra");
            }
        }
    }

    private static int actualizarStock(Connection conexion, int codProducto, int unidades, int stockAnterior)
            throws SQLException {
        String sql = "UPDATE productos SET STOCK = STOCK - ? WHERE CODPRODUCTO = ? AND STOCK >= ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, unidades);
            ps.setInt(2, codProducto);
            ps.setInt(3, unidades);
            int filas = ps.executeUpdate();
            if (filas != 1) {
                throw new SQLException("No se pudo actualizar el stock del producto " + codProducto);
            }
        }
        return stockAnterior - unidades;
    }
}
