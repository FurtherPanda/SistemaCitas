package service;

import model.Paciente;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class PacienteService {

    private static final String ARCHIVO_PACIENTES = "db/pacientes.csv";

    public static void altaPaciente(Scanner scanner) {

        System.out.println("\n=== ALTA DE PACIENTE ===");

        System.out.print("ID del paciente: ");
        String id = scanner.nextLine();

        System.out.print("Nombre del paciente: ");
        String nombre = scanner.nextLine();

        System.out.print("Edad: ");
        String edad = scanner.nextLine();

        Paciente paciente = new Paciente(id, nombre, edad);

        try (FileWriter fw = new FileWriter(ARCHIVO_PACIENTES, true)) {

            fw.write(paciente.toCSV() + System.lineSeparator());
            System.out.println("Paciente registrado correctamente.");

        } catch (IOException e) {
            System.out.println("Error al guardar el paciente.");
        }
    }

    public static void listarPacientes() {

        System.out.println("\n=== LISTA DE PACIENTES ===");

        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO_PACIENTES))) {

            String linea;

            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }

        } catch (IOException e) {
            System.out.println("No se pudo leer el archivo de pacientes.");
        }
    }
}
