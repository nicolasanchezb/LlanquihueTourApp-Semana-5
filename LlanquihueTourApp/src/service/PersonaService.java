package service;

import model.Persona;
import java.util.ArrayList;

public class PersonaService {

    private ArrayList<Persona> lista;

    public PersonaService(ArrayList<Persona> lista) {
        this.lista = lista;
    }

    public void mostrarPersonas() {
        for (Persona p : lista) {
            System.out.println(p);
        }
    }

    public Persona buscarPorRut(String rut) {
        for (Persona p : lista) {
            if (p.getRut().equals(rut)) {
                return p;
            }
        }
        return null;
    }
}