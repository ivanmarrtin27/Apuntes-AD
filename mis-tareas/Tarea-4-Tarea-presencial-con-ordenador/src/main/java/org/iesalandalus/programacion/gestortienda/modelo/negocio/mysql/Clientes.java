package org.iesalandalus.programacion.gestortienda.modelo.negocio.mysql;

import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

import org.iesalandalus.programacion.gestortienda.vista.Consola;

public class Clientes {

    private Clientes() {
    }

    public static void actualizarNumCompras(int codCliente) {
        Connection conexion = MySQL.establecerConexion();
        if (conexion == null) {
            System.out.println("No se pudo establecer la conexión con la base de datos");
            return;
        }

        String consultaConteo = "SELECT COUNT(*) FROM compras WHERE CODCLIENTE = ?";
        String consultaActualizacion = "UPDATE clientes SET numcompras = ? WHERE CODCLIENTE = ?";

        try (PreparedStatement sentenciaConteo = conexion.prepareStatement(consultaConteo)) {
            sentenciaConteo.setInt(1, codCliente);
            try (ResultSet resultado = sentenciaConteo.executeQuery()) {
                int numCompras = 0;
                if (resultado.next()) {
                    numCompras = resultado.getInt(1);
                }

                try (PreparedStatement sentenciaActualizacion = conexion.prepareStatement(consultaActualizacion)) {
                    sentenciaActualizacion.setInt(1, numCompras);
                    sentenciaActualizacion.setInt(2, codCliente);
                    int filas = sentenciaActualizacion.executeUpdate();
                    if (filas > 0) {
                        System.out.println("numcompras actualizado a " + numCompras + " para el cliente " + codCliente);
                    } else {
                        System.out.println("No existe el cliente con código " + codCliente);
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("ERROR MySQL: " + e.getMessage());
        }
    }

    public static void listadoClientes() {
        Connection conexion = MySQL.establecerConexion();
        if (conexion == null) {
            System.out.println("No se pudo establecer la conexión con la base de datos");
            return;
        }

        String consulta = "SELECT CODCLIENTE, NOMBRE, POBLACION, TLF, numcompras FROM clientes ORDER BY CODCLIENTE";
        List<Map<String, Object>> clientes = new ArrayList<>();

        try (PreparedStatement sentencia = conexion.prepareStatement(consulta);
             ResultSet resultado = sentencia.executeQuery()) {

            Consola.mostrarCabecera("Listado de clientes");
            System.out.printf("%-12s %-25s %-35s %-12s %-10s%n",
                    "CODCLIENTE", "NOMBRE", "POBLACION", "TLF", "numcompras");
            System.out.println("-".repeat(96));

            while (resultado.next()) {
                int codCliente = resultado.getInt("CODCLIENTE");
                String nombre = resultado.getString("NOMBRE");
                String poblacion = resultado.getString("POBLACION");
                String tlf = resultado.getString("TLF");
                int numCompras = resultado.getInt("numcompras");

                System.out.printf("%-12d %-25s %-35s %-12s %-10d%n",
                        codCliente, nombre, poblacion, tlf == null ? "" : tlf, numCompras);

                Map<String, Object> cliente = new LinkedHashMap<>();
                cliente.put("CODCLIENTE", codCliente);
                cliente.put("NOMBRE", nombre);
                cliente.put("POBLACION", poblacion);
                cliente.put("TLF", tlf);
                cliente.put("numcompras", numCompras);
                clientes.add(cliente);
            }

            if (clientes.isEmpty()) {
                System.out.println("No hay clientes registrados.");
            } else {
                System.out.println("-".repeat(96));
                System.out.println("Total de clientes: " + clientes.size());
            }
        } catch (SQLException e) {
            System.out.println("ERROR MySQL: " + e.getMessage());
            return;
        }

        System.out.flush();
        if (!Consola.leerConfirmacionSN("¿Desea exportar los datos a datos/clientes.json? (S/N): ")) {
            System.out.println("Exportación cancelada.");
            return;
        }

        File fichero = new File("datos" + File.separator + "clientes.json");
        File carpeta = fichero.getParentFile();
        if (carpeta != null && !carpeta.exists() && !carpeta.mkdirs()) {
            System.out.println("ERROR: no se pudo crear el directorio datos");
            return;
        }

        try {
            ObjectMapper mapper = new ObjectMapper();
            Map<String, Object> raiz = new LinkedHashMap<>();
            raiz.put("cliente", clientes);
            mapper.writerWithDefaultPrettyPrinter().writeValue(fichero, raiz);
            System.out.println("Datos exportados correctamente a " + fichero.getPath());
        } catch (StreamWriteException e) {
            System.out.println("ERROR: el fichero json " + fichero.getName() + " presenta errores de sintaxis");
            System.out.println(e.getMessage());
        } catch (DatabindException e) {
            System.out.println("ERROR: el fichero json " + fichero.getName() + " presenta errores relacionados con el mapeo.");
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println("ERROR de entrada/salida en el fichero " + fichero.getName());
            System.out.println(e.getMessage());
        } catch (LinkageError e) {
            System.out.println("ERROR: falta una dependencia de Jackson en el classpath (" + e.getMessage() + ").");
            System.out.println("Ejecute con .\\gradlew.bat run o refresque el proyecto Gradle en el IDE.");
        }
    }

    public static void convierteAXml() {
        File origen = new File("datos" + File.separator + "clientes.json");
        if (!origen.exists()) {
            System.out.println("ERROR: no existe el fichero datos/clientes.json. Ejecute primero el listado y exporte a JSON.");
            return;
        }

        File destino = new File("clientes.xml");

        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode jsonNode = mapper.readTree(origen);
            if (jsonNode.isArray()) {
                ObjectNode wrapper = mapper.createObjectNode();
                wrapper.set("cliente", jsonNode);
                jsonNode = wrapper;
            }
            XmlMapper xmlMapper = new XmlMapper();
            xmlMapper.writerWithDefaultPrettyPrinter()
                    .withRootName("clientes")
                    .writeValue(destino, jsonNode);
            System.out.println("Datos convertidos correctamente a " + destino.getPath());
        } catch (StreamReadException e) {
            System.out.println("ERROR: el fichero json " + origen.getName() + " presenta errores de sintaxis");
            System.out.println(e.getMessage());
        } catch (StreamWriteException e) {
            System.out.println("ERROR: el fichero xml " + destino.getName() + " presenta errores de sintaxis");
            System.out.println(e.getMessage());
        } catch (DatabindException e) {
            System.out.println("ERROR: el fichero json " + origen.getName() + " presenta errores relacionados con el mapeo.");
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println("ERROR de entrada/salida en el fichero " + origen.getName());
            System.out.println(e.getMessage());
        } catch (LinkageError e) {
            System.out.println("ERROR: no se encontró Jackson XML (XmlMapper) en el classpath.");
            System.out.println("Causa: " + e);
            System.out.println("Solución: ejecute .\\gradlew.bat run (incluye jackson-dataformat-xml) o sincronice Gradle en el IDE.");
        }
    }
}
