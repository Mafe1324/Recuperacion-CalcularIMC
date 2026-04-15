package view;

import controller.Controlador;
import model.Persona;

import javax.swing.*;

public class Registro extends JFrame {

    Resultado resultado;
    AcercaDe acerca;
    JTextField txtNombre, txtEdad, txtPeso, txtAltura;
    JButton btnGuardar, btnResultado, btnAcerca;
    Controlador controlador;

    public Registro() {

        setTitle("Sistema IMC");
        setSize(350, 330);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel l1 = new JLabel("Nombre");
        l1.setBounds(20, 20, 100, 20);
        add(l1);

        txtNombre = new JTextField();
        txtNombre.setBounds(120, 20, 150, 20);
        add(txtNombre);

        JLabel l2 = new JLabel("Edad");
        l2.setBounds(20, 60, 100, 20);
        add(l2);

        txtEdad = new JTextField();
        txtEdad.setBounds(120, 60, 150, 20);
        add(txtEdad);

        JLabel l3 = new JLabel("Peso");
        l3.setBounds(20, 100, 100, 20);
        add(l3);

        txtPeso = new JTextField();
        txtPeso.setBounds(120, 100, 150, 20);
        add(txtPeso);

        JLabel l4 = new JLabel("Altura");
        l4.setBounds(20, 140, 100, 20);
        add(l4);

        txtAltura = new JTextField();
        txtAltura.setBounds(120, 140, 150, 20);
        add(txtAltura);

        btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(20, 200, 100, 30);
        add(btnGuardar);

        btnResultado = new JButton("Resultado");
        btnResultado.setBounds(130, 200, 110, 30);
        add(btnResultado);

        btnAcerca = new JButton("Acerca de");
        btnAcerca.setBounds(90, 245, 120, 30);
        add(btnAcerca);

        btnGuardar.addActionListener(e -> guardarDatos());
        btnResultado.addActionListener(e -> verResultado());
        btnAcerca.addActionListener(e -> abrirAcerca());
    }

    public void setControlador(Controlador controlador) {
        this.controlador = controlador;
    }

    public void setResultado(Resultado resultado) {
        this.resultado = resultado;
    }

    public void setAcercaDe(AcercaDe acerca) {
        this.acerca = acerca;
    }

    public void guardarDatos() {

        if (Integer.parseInt(txtEdad.getText()) <= 0 || Double.parseDouble(txtPeso.getText()) <= 0
                || Double.parseDouble(txtAltura.getText()) <= 0) {
            throw new IllegalArgumentException("Datos invalidos");
        }

        double imc = controlador.calcularImc(Double.parseDouble(txtPeso.getText()),
                Double.parseDouble(txtAltura.getText()));

        String clasificacion = controlador.clasificar(imc);

        Persona persona = new Persona(txtNombre.getText(), Integer.parseInt(txtEdad.getText()),
                Double.parseDouble(txtPeso.getText()), Double.parseDouble(txtAltura.getText()));

        persona.setImc(imc);
        persona.setClasificacion(clasificacion);
        try {
            controlador.guardar(persona);
            JOptionPane.showMessageDialog(null, "Se guardó bien");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error en datos");
        }
    }

    public void verResultado() {
        resultado.actualizarDatos();
        resultado.setVisible(true);
    }

    public void abrirAcerca() {
        acerca.setVisible(true);
    }
}