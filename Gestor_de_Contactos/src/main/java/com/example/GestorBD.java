package com.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GestorBD {
    // La conexión no se realiza en esta versión para pruebas sin base de datos

    public boolean connect() {
        // Simula una conexión exitosa
        System.out.println("Conexión a la base de datos simulada.");
        return true;
    }

    public void agregarContacto(String nombre, String apellidos, String telefonoMovil, String telefonoFijo, String email, String direccion, String fechaNacimiento, String notas) throws SQLException {
        // Simula la adición a la base de datos
        System.out.println("Contacto agregado (simulado): " + nombre + " " + apellidos);
    }

    public Object[][] listarContactos() throws SQLException {
        // Simula la lectura de la base de datos
        return new Object[][]{
                {"1", "Juan", "Pérez", "612345678", "951234567", "juan.perez@example.com", "Calle Falsa 123", "1990-05-15", "Notas de Juan"},
                {"2", "María", "Gómez", "687654321", "", "maria.gomez@example.com", "Avenida Inventada 45", "1988-11-20", ""}
        };
    }

    public Object[] obtenerContactoPorId(int id) throws SQLException {
        // Simula la obtención de un contacto por ID
        if (id == 1) {
            return new Object[]{"1", "Juan", "Pérez", "612345678", "951234567", "juan.perez@example.com", "Calle Falsa 123", "1990-05-15", "Notas de Juan"};
        } else if (id == 2) {
            return new Object[]{"2", "María", "Gómez", "687654321", "", "maria.gomez@example.com", "Avenida Inventada 45", "1988-11-20", ""};
        }
        return null;
    }

    public void modificarContacto(int id, String nombre, String apellidos, String telefonoMovil, String telefonoFijo, String email, String direccion, String fechaNacimiento, String notas) throws SQLException {
        // Simula la modificación en la base de datos
        System.out.println("Contacto con ID " + id + " modificado (simulado) a: " + nombre + " " + apellidos);
    }

    public boolean eliminarContacto(int id) throws SQLException {
        // Simula la eliminación de un contacto
        System.out.println("Contacto con ID " + id + " eliminado (simulado).");
        return true;
    }

    public Object[][] buscarContactos(String criterio) throws SQLException {
        // Simula la búsqueda de contactos
        if (criterio.equalsIgnoreCase("Juan")) {
            return new Object[][]{{"1", "Juan", "Pérez", "612345678", "951234567", "juan.perez@example.com", "Calle Falsa 123", "1990-05-15", "Notas de Juan"}};
        } else if (criterio.equalsIgnoreCase("Gómez")) {
            return new Object[][]{{"2", "María", "Gómez", "687654321", "", "maria.gomez@example.com", "Avenida Inventada 45", "1988-11-20", ""}};
        }
        return new Object[0][9];
    }

    public String[] getColumnNames() {
        return new String[]{"ID", "Nombre", "Apellidos", "Teléfono Móvil", "Teléfono Fijo", "Email", "Dirección", "Fecha de Nacimiento", "Notas"};
    }

    public void disconnect() {
        // Simula la desconexión
        System.out.println("Conexión a la base de datos simulada cerrada.");
    }

    @Override
    protected void finalize() throws Throwable {
        disconnect();
        super.finalize();
    }
}