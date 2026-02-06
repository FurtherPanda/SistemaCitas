package model;

public class Doctor {

    private String id;
    private String nombre;
    private String especialidad;

    public Doctor(String id, String nombre, String especialidad) {
        this.id = id;
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    public String toCSV() {
        return id + "," + nombre + "," + especialidad;
    }
}

