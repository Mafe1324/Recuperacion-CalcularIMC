package view;

import javax.swing.*;

public class AcercaDe extends JFrame {

    public AcercaDe() {
        setTitle("Acerca de");
        setSize(300, 220);
        setLayout(null);

        JTextArea info = new JTextArea();
        info.setBounds(20, 20, 240, 140);

        info.setText(
            "Nombre: Mafe Huertas \n" +
            "Programa: ADSO\n" +
            "Fecha: 2026\n\n" +
            "Aplicación para calcular\n" +
            "el IMC, Como recuperacion de MVC"
        );

        info.setEditable(false);
        add(info);
    }
}