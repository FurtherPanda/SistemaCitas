package model;

public class Paciente {

    private String id;
    private String nombre;
    private String edad;

    public Paciente(String id, String nombre, String edad) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
    }

    public String toCSV() {
        return id + "," + nombre + "," + edad;
    }
}
