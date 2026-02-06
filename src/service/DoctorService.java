package service;

import model.Doctor;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class DoctorService {

    private static final String ARCHIVO_DOCTORES = "doctores.csv";

    public static void altaDoctor(Scanner scanner) {

        System.out.println("\n=== ALTA DE DOCTOR ===");

        System.out.print("ID del doctor: ");
        String id = scanner.nextLine();

        System.out.print("Nombre del doctor: ");
        String nombre = scanner.nextLine();

        System.out.print("Especialidad: ");
        String especialidad = scanner.nextLine();

        Doctor doctor = new Doctor(id, nombre, especialidad);

        try (FileWriter fw = new FileWriter(ARCHIVO_DOCTORES, true)) {

            fw.write(doctor.toCSV() + System.lineSeparator());
            System.out.println("Doctor registrado correctamente.");

        } catch (IOException e) {
            System.out.println("Error al guardar el doctor.");
        }
    }

    public static void listarDoctores() {

        System.out.println("\n=== LISTA DE DOCTORES ===");

        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO_DOCTORES))) {

            String linea;

            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }

        } catch (IOException e) {
            System.out.println("No se pudo leer el archivo de doctores.");
        }
    }
}
