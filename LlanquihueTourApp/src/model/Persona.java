package model;

public class Persona {
    private String nombre;
    private String rut;
    private String tipo;

    public Persona(String nombre, String rut, String tipo) {
        this.nombre = nombre;
        this.rut = rut;
        this.tipo = tipo;
    }

    public String getNombre() { return nombre; }
    public String getRut() { return rut; }
    public String getTipo() { return tipo; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setRut(String rut) { this.rut = rut; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    @Override
    public String toString() {
        return "Nombre: " + nombre + ", RUT: " + rut + ", Tipo: " + tipo;
    }
}