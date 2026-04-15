package model;

import java.util.ArrayList;

public class Datos {

    private ArrayList<Persona> listaPersonas;

    public Datos() {
        listaPersonas = new ArrayList<Persona>();
    }

    public void guardarPersona(Persona persona) {
        listaPersonas.add(persona);
    }

    public ArrayList<Persona> obtenerPersonas() {
        return listaPersonas;
    }
}