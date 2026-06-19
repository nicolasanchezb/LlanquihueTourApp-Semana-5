package app;

import model.Persona;
import service.PersonaService;
import util.ArchivoUtil;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Persona> personas = ArchivoUtil.leerArchivo();

        PersonaService service = new PersonaService(personas);

        System.out.println("\n=== LISTA DE PERSONAS ===");
        service.mostrarPersonas();

        System.out.println("\n=== BUSQUEDA ===");
        Persona encontrada = service.buscarPorRut("12345678-9");

        if (encontrada != null) {
            System.out.println("Encontrado: " + encontrada);
        } else {
            System.out.println("No encontrado");
        }
    }
}