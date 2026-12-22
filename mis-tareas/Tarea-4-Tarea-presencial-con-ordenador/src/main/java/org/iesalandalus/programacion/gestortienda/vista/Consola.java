package org.iesalandalus.programacion.gestortienda.vista;

import org.iesalandalus.programacion.utilidades.Entrada;

public final class Consola {

    private Consola() {
    }

    public static void mostrarCabecera(String mensaje) {
        System.out.printf("%n%s%n", mensaje);
        System.out.println("-".repeat(Math.max(mensaje.length(), 1)));
    }

    public static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        System.out.flush();
        return Entrada.entero();
    }

    public static float leerReal(String mensaje) {
        System.out.print(mensaje);
        System.out.flush();
        return Entrada.real();
    }

    public static String leerCadena(String mensaje) {
        System.out.print(mensaje);
        System.out.flush();
        try {
            String valor = Entrada.cadena();
            if (valor == null) {
                System.out.println();
                System.out.println("ERROR: no hay entrada disponible (stdin cerrado o vacío).");
                return "";
            }
            return valor.trim();
        } catch (RuntimeException e) {
            System.out.println();
            System.out.println("ERROR: no se pudo leer la respuesta (" + e.getClass().getSimpleName() + ").");
            return "";
        }
    }

    public static boolean leerConfirmacionSN(String mensaje) {
        String respuesta = leerCadena(mensaje);
        if (respuesta.isEmpty()) {
            return false;
        }
        String normalizada = respuesta.toLowerCase();
        if (normalizada.equals("s") || normalizada.equals("si") || normalizada.equals("sí")
                || normalizada.equals("y") || normalizada.equals("yes")) {
            return true;
        }
        if (normalizada.equals("n") || normalizada.equals("no")) {
            return false;
        }
        System.out.println("Respuesta no reconocida (\"" + respuesta + "\"). Se interpreta como N.");
        return false;
    }
}
