package controller;

import java.util.ArrayList;

import model.Datos;
import model.Persona;
import model.Logica;

public class Controlador {
    private Persona persona;
    private Logica procesos;
    private Datos data;

    public void setProcesos(Logica procesos) {
        this.procesos = procesos;
    }

    public void setData(Datos data) {
        this.data = data;
    }

    public void guardar(Persona persona) {
        data.guardarPersona(persona);
    }

    public Persona obtener() {
        return persona;
    }

    public double calcularImc(double peso, double altura) {
        return procesos.calcularImc(peso, altura);
    }

    public String clasificar(double imc) {
        return procesos.clasificar(imc);
    }

    public ArrayList<Persona> listarPersonas() {
        return data.obtenerPersonas();
    }
}