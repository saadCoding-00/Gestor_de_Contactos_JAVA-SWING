package com.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.table.DefaultTableModel;
import java.sql.SQLException;
import java.util.Arrays;

public class GestorUI extends JFrame {

    private JButton agregarContacto, listarContacto, modificarContacto, eliminarContacto, buscarContacto;
    private JTable resultTable;
    private DefaultTableModel tableModel;
    private GestorBD dbManager; // No se inicializa la conexión aquí

    public GestorUI() {
        dbManager = new GestorBD();
        initializeComponents();
        setupLayout();
        setupListeners();
        // No se intenta listar contactos al inicio sin conexión
    }

    private void initializeComponents() {
        agregarContacto = new JButton("Añadir Contacto");
        listarContacto = new JButton("Listar Contactos");
        modificarContacto = new JButton("Modificar Contacto");
        eliminarContacto = new JButton("Eliminar Contacto");
        buscarContacto = new JButton("Buscar Contacto");

        tableModel = new DefaultTableModel(new Object[][]{
                {"1", "Juan", "Pérez", "612345678", "951234567", "juan.perez@example.com", "Calle Falsa 123", "1990-05-15", "Notas de Juan"},
                {"2", "María", "Gómez", "687654321", "", "maria.gomez@example.com", "Avenida Inventada 45", "1988-11-20", ""}
        }, new String[]{"ID", "Nombre", "Apellidos", "Teléfono Móvil", "Teléfono Fijo", "Email", "Dirección", "Fecha de Nacimiento", "Notas"});
        resultTable = new JTable(tableModel);
    }

    private void setupLayout() {
        setTitle("Gestor Contactos (Sin Conexión)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel gestionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        gestionPanel.add(agregarContacto);
        gestionPanel.add(listarContacto);
        gestionPanel.add(modificarContacto);
        gestionPanel.add(eliminarContacto);
        gestionPanel.add(buscarContacto);

        JPanel resultPanel = new JPanel(new BorderLayout());
        JScrollPane scrollPane = new JScrollPane(resultTable);
        resultPanel.add(scrollPane, BorderLayout.CENTER);

        add(gestionPanel, BorderLayout.NORTH);
        add(resultPanel, BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }

    private void setupListeners() {
        agregarContacto.addActionListener(e -> mostrarFormularioAgregar());
        listarContacto.addActionListener(e -> mostrarListaSimulada()); // Simula la lista
        modificarContacto.addActionListener(e -> mostrarFormularioModificar());
        eliminarContacto.addActionListener(e -> eliminarContactoSimulado()); // Simula la eliminación
        buscarContacto.addActionListener(e -> mostrarFormularioBuscarSimulado()); // Simula la búsqueda
    }

    private void mostrarFormularioAgregar() {
        JDialog agregarDialog = new JDialog(this, "Añadir Nuevo Contacto", true);
        JPanel panel = new JPanel(new GridLayout(9, 2, 5, 5));

        JTextField nombreField = new JTextField(20);
        JTextField apellidosField = new JTextField(20);
        JTextField telefonoMovilField = new JTextField(20);
        JTextField telefonoFijoField = new JTextField(20);
        JTextField emailField = new JTextField(20);
        JTextField direccionField = new JTextField(20);
        JTextField fechaNacimientoField = new JTextField(20);
        JTextArea notasArea = new JTextArea(5, 20);
        JScrollPane notasScrollPane = new JScrollPane(notasArea);

        panel.add(new JLabel("Nombre (obligatorio):"));
        panel.add(nombreField);
        panel.add(new JLabel("Apellidos (obligatorio):"));
        panel.add(apellidosField);
        panel.add(new JLabel("Teléfono Móvil (obligatorio):"));
        panel.add(telefonoMovilField);
        panel.add(new JLabel("Teléfono Fijo (opcional):"));
        panel.add(telefonoFijoField);
        panel.add(new JLabel("Email (obligatorio):"));
        panel.add(emailField);
        panel.add(new JLabel("Dirección (opcional):"));
        panel.add(direccionField);
        panel.add(new JLabel("Fecha de Nacimiento (opcional):"));
        panel.add(fechaNacimientoField);
        panel.add(new JLabel("Notas Adicionales (opcional):"));
        panel.add(notasScrollPane);

        JButton guardarButton = new JButton("Guardar");
        guardarButton.addActionListener(e -> {
            String nombre = nombreField.getText().trim();
            String apellidos = apellidosField.getText().trim();
            String telefonoMovil = telefonoMovilField.getText().trim();
            String email = emailField.getText().trim();

            if (nombre.isEmpty() || apellidos.isEmpty() || telefonoMovil.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(agregarDialog, "Los campos Nombre, Apellidos, Teléfono Móvil y Email son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!email.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
                JOptionPane.showMessageDialog(agregarDialog, "Formato de email no válido.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Simulación de agregar (solo a la tabla local)
            tableModel.addRow(new Object[]{tableModel.getRowCount() + 1, nombre, apellidos, telefonoMovil, telefonoFijoField.getText().trim(), email, direccionField.getText().trim(), fechaNacimientoField.getText().trim(), notasArea.getText().trim()});
            JOptionPane.showMessageDialog(agregarDialog, "Contacto añadido (simulado).", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            agregarDialog.dispose();
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(guardarButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        agregarDialog.add(panel);
        agregarDialog.pack();
        agregarDialog.setLocationRelativeTo(this);
        agregarDialog.setVisible(true);
    }

    private void mostrarListaSimulada() {
        // La lista ya se carga al inicializar la tabla en initializeComponents
        JOptionPane.showMessageDialog(this, "Mostrando lista de contactos (simulado).", "Información", JOptionPane.INFORMATION_MESSAGE);
    }

    private void mostrarFormularioModificar() {
        String idStr = JOptionPane.showInputDialog(this, "Ingrese el ID del contacto a modificar:", "Modificar Contacto", JOptionPane.QUESTION_MESSAGE);
        if (idStr != null && !idStr.isEmpty()) {
            try {
                int id = Integer.parseInt(idStr) - 1; // Ajustar al índice de la tabla
                if (id >= 0 && id < tableModel.getRowCount()) {
                    JDialog modificarDialog = new JDialog(this, "Modificar Contacto", true);
                    JPanel panel = new JPanel(new GridLayout(10, 2, 5, 5));

                    JTextField idField = new JTextField(tableModel.getValueAt(id, 0).toString(), 5);
                    idField.setEditable(false);
                    JTextField nombreField = new JTextField(tableModel.getValueAt(id, 1).toString(), 20);
                    JTextField apellidosField = new JTextField(tableModel.getValueAt(id, 2).toString(), 20);
                    JTextField telefonoMovilField = new JTextField(tableModel.getValueAt(id, 3).toString(), 20);
                    JTextField telefonoFijoField = new JTextField(tableModel.getValueAt(id, 4).toString(), 20);
                    JTextField emailField = new JTextField(tableModel.getValueAt(id, 5).toString(), 20);
                    JTextField direccionField = new JTextField(tableModel.getValueAt(id, 6).toString(), 20);
                    JTextField fechaNacimientoField = new JTextField(tableModel.getValueAt(id, 7).toString(), 20);
                    JTextArea notasArea = new JTextArea(tableModel.getValueAt(id, 8).toString(), 5, 20);
                    JScrollPane notasScrollPane = new JScrollPane(notasArea);

                    panel.add(new JLabel("ID:"));
                    panel.add(idField);
                    panel.add(new JLabel("Nombre (obligatorio):"));
                    panel.add(nombreField);
                    panel.add(new JLabel("Apellidos (obligatorio):"));
                    panel.add(apellidosField);
                    panel.add(new JLabel("Teléfono Móvil (obligatorio):"));
                    panel.add(telefonoMovilField);
                    panel.add(new JLabel("Teléfono Fijo (opcional):"));
                    panel.add(telefonoFijoField);
                    panel.add(new JLabel("Email (obligatorio):"));
                    panel.add(emailField);
                    panel.add(new JLabel("Dirección (opcional):"));
                    panel.add(direccionField);
                    panel.add(new JLabel("Fecha de Nacimiento (opcional):"));
                    panel.add(fechaNacimientoField);
                    panel.add(new JLabel("Notas Adicionales (opcional):"));
                    panel.add(notasScrollPane);

                    JButton guardarButton = new JButton("Guardar Cambios");
                    guardarButton.addActionListener(e2 -> {
                        String nombre = nombreField.getText().trim();
                        String apellidos = apellidosField.getText().trim();
                        String telefonoMovil = telefonoMovilField.getText().trim();
                        String email = emailField.getText().trim();

                        if (nombre.isEmpty() || apellidos.isEmpty() || telefonoMovil.isEmpty() || email.isEmpty()) {
                            JOptionPane.showMessageDialog(modificarDialog, "Los campos Nombre, Apellidos, Teléfono Móvil y Email son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
                            return;
                        }

                        if (!email.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
                            JOptionPane.showMessageDialog(modificarDialog, "Formato de email no válido.", "Error", JOptionPane.ERROR_MESSAGE);
                            return;
                        }

                        // Simulación de modificación (solo en la tabla local)
                        tableModel.setValueAt(nombre, id, 1);
                        tableModel.setValueAt(apellidos, id, 2);
                        tableModel.setValueAt(telefonoMovil, id, 3);
                        tableModel.setValueAt(telefonoFijoField.getText().trim(), id, 4);
                        tableModel.setValueAt(email, id, 5);
                        tableModel.setValueAt(direccionField.getText().trim(), id, 6);
                        tableModel.setValueAt(fechaNacimientoField.getText().trim(), id, 7);
                        tableModel.setValueAt(notasArea.getText().trim(), id, 8);

                        JOptionPane.showMessageDialog(modificarDialog, "Contacto modificado (simulado).", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                        modificarDialog.dispose();
                    });

                    JPanel buttonPanel = new JPanel();
                    buttonPanel.add(guardarButton);
                    panel.add(buttonPanel, BorderLayout.SOUTH);

                    modificarDialog.add(panel);
                    modificarDialog.pack();
                    modificarDialog.setLocationRelativeTo(this);
                    modificarDialog.setVisible(true);

                } else {
                    JOptionPane.showMessageDialog(this, "No se encontró ningún contacto con el ID: " + (id + 1), "Error", JOptionPane.ERROR_MESSAGE);
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Por favor, ingrese un ID válido.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void eliminarContactoSimulado() {
        String idStr = JOptionPane.showInputDialog(this, "Ingrese el ID del contacto a eliminar:", "Eliminar Contacto", JOptionPane.QUESTION_MESSAGE);
        if (idStr != null && !idStr.isEmpty()) {
            try {
                int id = Integer.parseInt(idStr) - 1; // Ajustar al índice de la tabla
                if (id >= 0 && id < tableModel.getRowCount()) {
                    int confirmacion = JOptionPane.showConfirmDialog(this, "¿Está seguro de que desea eliminar el contacto con ID " + (id + 1) + "?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
                    if (confirmacion == JOptionPane.YES_OPTION) {
                        tableModel.removeRow(id);
                        JOptionPane.showMessageDialog(this, "Contacto eliminado (simulado).", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "No se encontró ningún contacto con el ID: " + (id + 1), "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Por favor, ingrese un ID válido.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void mostrarFormularioBuscarSimulado() {
        JPanel buscarPanel = new JPanel(new FlowLayout());
        JTextField buscarField = new JTextField(20);
        JButton buscarButton = new JButton("Buscar");
        buscarPanel.add(new JLabel("Buscar por Nombre o Apellido:"));
        buscarPanel.add(buscarField);
        buscarPanel.add(buscarButton);

        JDialog buscarDialog = new JDialog(this, "Buscar Contacto", true);
        buscarDialog.setLayout(new BorderLayout());
        buscarDialog.add(buscarPanel, BorderLayout.NORTH);

        DefaultTableModel buscarTableModel = new DefaultTableModel(new Object[0][tableModel.getColumnCount()], tableModel.getColumnIdentifiers());
        JTable buscarResultTable = new JTable(buscarTableModel);
        JScrollPane buscarScrollPane = new JScrollPane(buscarResultTable);
        buscarDialog.add(buscarScrollPane, BorderLayout.CENTER);

        buscarButton.addActionListener(e -> {
            String criterio = buscarField.getText().trim().toLowerCase();
            buscarTableModel.setRowCount(0);
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                String nombre = tableModel.getValueAt(i, 1).toString().toLowerCase();
                String apellidos = tableModel.getValueAt(i, 2).toString().toLowerCase();
                if (nombre.contains(criterio) || apellidos.contains(criterio)) {
                    Object[] rowData = new Object[tableModel.getColumnCount()];
                    for (int j = 0; j < tableModel.getColumnCount(); j++) {
                        rowData[j] = tableModel.getValueAt(i, j);
                    }
                    buscarTableModel.addRow(rowData);
                }
            }
            if (buscarTableModel.getRowCount() == 0) {
                JOptionPane.showMessageDialog(buscarDialog, "No se encontraron contactos con ese criterio.", "Información", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        buscarDialog.pack();
        buscarDialog.setLocationRelativeTo(this);
        buscarDialog.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GestorUI ui = new GestorUI();
            ui.setVisible(true);
        });
    }

    // El método finalize se comenta o elimina para evitar intentos de desconexión
    // @Override
    // protected void finalize() throws Throwable {
    //     dbManager.disconnect();
    //     super.finalize();
    // }
}

package com.example;

public class SQLClient {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() ->{
                GestorUI ui = new GestorUI();
                ui.setVisible(true);
        });
    }
}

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
                {"2", "María", "Gómez", "687654321", "", "maria.gomez@example.com", "Avenida Inventada 4