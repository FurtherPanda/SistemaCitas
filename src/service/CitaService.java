package service;

import model.Cita;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class CitaService {

    private static final String ARCHIVO_CITAS = "db/citas.csv";
    private static final String ARCHIVO_DOCTORES = "db/doctores.csv";
    private static final String ARCHIVO_PACIENTES = "db/pacientes.csv";

    public static void crearCita(Scanner scanner) {

        new File("db").mkdirs();

        System.out.println("\n=== CREAR CITA ===");

        System.out.print("ID de la cita: ");
        String id = scanner.nextLine();

        System.out.print("Fecha y hora (YYYY-MM-DD HH:MM): ");
        String fechaHora = scanner.nextLine();

        System.out.print("Motivo de la cita: ");
        String motivo = scanner.nextLine();

        System.out.println("\n--- DOCTORES DISPONIBLES ---");
        listarArchivo(ARCHIVO_DOCTORES);

        System.out.print("ID del doctor: ");
        String idDoctor = scanner.nextLine();

        if (!existeRegistro(ARCHIVO_DOCTORES, idDoctor)) {
            System.out.println("El doctor no existe.");
            return;
        }

        System.out.println("\n--- PACIENTES REGISTRADOS ---");
        listarArchivo(ARCHIVO_PACIENTES);

        System.out.print("ID del paciente: ");
        String idPaciente = scanner.nextLine();

        if (!existeRegistro(ARCHIVO_PACIENTES, idPaciente)) {
            System.out.println("El paciente no existe.");
            return;
        }

        Cita cita = new Cita(id, fechaHora, motivo, idDoctor, idPaciente);

        try (FileWriter fw = new FileWriter(ARCHIVO_CITAS, true)) {
            fw.write(cita.toCSV() + System.lineSeparator());
            System.out.println("Cita creada correctamente.");
        } catch (IOException e) {
            System.out.println("Error al guardar la cita.");
        }
    }

    public static void listarCitas() {

        System.out.println("\n=== LISTA DE CITAS ===");
        listarArchivo(ARCHIVO_CITAS);
    }

    private static void listarArchivo(String ruta) {
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.out.println("No hay registros disponibles.");
        }
    }

    private static boolean existeRegistro(String ruta, String idBuscado) {
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.startsWith(idBuscado + ",")) {
                    return true;
                }
            }
        } catch (IOException e) {
            return false;
        }
        return false;
    }
}
