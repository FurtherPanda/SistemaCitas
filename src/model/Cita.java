package model;

public class Cita {

    private String id;
    private String fechaHora;
    private String motivo;
    private String idDoctor;
    private String idPaciente;

    public Cita(String id, String fechaHora, String motivo, String idDoctor, String idPaciente) {
        this.id = id;
        this.fechaHora = fechaHora;
        this.motivo = motivo;
        this.idDoctor = idDoctor;
        this.idPaciente = idPaciente;
    }

    public String toCSV() {
        return id + "," + fechaHora + "," + motivo + "," + idDoctor + "," + idPaciente;
    }
}

