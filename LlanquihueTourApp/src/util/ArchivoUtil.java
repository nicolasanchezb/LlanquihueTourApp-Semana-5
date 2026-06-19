package util;

import model.Persona;
import java.io.*;
import java.util.ArrayList;

public class ArchivoUtil {

    public static ArrayList<Persona> leerArchivo() {
        ArrayList<Persona> lista = new ArrayList<>();

        // Ruta automática (NO FALLA)
        String ruta = System.getProperty("user.dir") + "/src/data/personas.txt";
        System.out.println("Leyendo desde: " + ruta);

        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");

                if (datos.length == 3) {
                    String nombre = datos[0];
                    String rut = datos[1];
                    String tipo = datos[2];

                    Persona p = new Persona(nombre, rut, tipo);
                    lista.add(p);
                }
            }

        } catch (IOException e) {
            System.out.println("Error al leer archivo: " + e.getMessage());
        }

        return lista;
    }
}