package view;

import controller.Controlador;
import model.Persona;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class Resultado extends JFrame {

    private Controlador controlador;
    private JTable tabla;
    private DefaultTableModel modeloTabla;

    public Resultado() {
        construirVentana();
    }

    public void setControlador(Controlador controlador) {
        this.controlador = controlador;
    }

    private void construirVentana() {

        setTitle("IMC - Consulta de datos");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JLabel titulo = new JLabel("Personas Registradas", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        titulo.setBorder(BorderFactory.createEmptyBorder(12, 0, 8, 0));

        String[] columnas = {"Nombre", "Edad", "Peso", "Altura", "IMC", "Clasificación"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabla = new JTable(modeloTabla);
        tabla.setRowHeight(24);
        tabla.setFont(new Font("Arial", Font.PLAIN, 13));
        tabla.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setFillsViewportHeight(true);

        // Centrar columnas
        DefaultTableCellRenderer centrado = new DefaultTableCellRenderer();
        centrado.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < tabla.getColumnCount(); i++) {
            tabla.getColumnModel().getColumn(i).setCellRenderer(centrado);
        }

        JScrollPane scrollPane = new JScrollPane(tabla);

        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.addActionListener(e -> dispose());

        JPanel panelBoton = new JPanel();
        panelBoton.add(btnCerrar);

        add(titulo, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(panelBoton, BorderLayout.SOUTH);
    }

    public void actualizarDatos() {
        if (controlador == null) {
            JOptionPane.showMessageDialog(this, "Controlador no inicializado");
            return;
        }

        modeloTabla.setRowCount(0);

        ArrayList<Persona> lista = controlador.listarPersonas();

        for (Persona p : lista) {
            modeloTabla.addRow(new Object[]{
                    p.getNombre(),
                    p.getEdad(),
                    p.getPeso(),
                    p.getAltura(),
                    String.format("%.2f", p.getImc()),
                    p.getClasificacion()
            });
        }
    }
}