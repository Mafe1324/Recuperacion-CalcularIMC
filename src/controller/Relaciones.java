package controller;

import model.Datos;
import model.Logica;
import view.AcercaDe;
import view.Registro;
import view.Resultado;

public class Relaciones {

    public Relaciones() {

        Registro formulario = new Registro();
        Resultado resultado = new Resultado();
        AcercaDe acerca = new AcercaDe();

        Logica procesos = new Logica();
        Controlador controlador = new Controlador();
        Datos data = new Datos();

        formulario.setControlador(controlador);
        formulario.setResultado(resultado);
        formulario.setAcercaDe(acerca);

        resultado.setControlador(controlador);

        controlador.setData(data);
        controlador.setProcesos(procesos);

        formulario.setVisible(true);
    }
}