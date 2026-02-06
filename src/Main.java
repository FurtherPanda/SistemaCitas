import java.util.Scanner;
import service.AuthService;
import service.CitaService;
import service.DoctorService;
import service.PacienteService;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Sistema de Administración de Citas - Consultorio Clínico");

        boolean autenticado = false;

        while (!autenticado) {
            autenticado = AuthService.login(scanner);
            if (!autenticado) {
                System.out.println("Credenciales incorrectas. Intente nuevamente.\n");
            }
        }

        int opcion = 0;

        do {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Dar de alta doctor");
            System.out.println("2. Listar doctores");
            System.out.println("3. Dar de alta paciente");
            System.out.println("4. Listar pacientes");
            System.out.println("5. Crear cita");
            System.out.println("6. Listar citas");
            System.out.println("7. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {

                    case 1:
                        DoctorService.altaDoctor(scanner);
                        break;

                    case 2:
                        DoctorService.listarDoctores();
                        break;

                    case 3:
                        PacienteService.altaPaciente(scanner);
                        break;

                    case 4:
                        PacienteService.listarPacientes();
                        break;

                    case 5:
                        CitaService.crearCita(scanner);
                        break;

                    case 6:
                        CitaService.listarCitas();
                        break;

                    case 7:
                        System.out.println("Saliendo del sistema...");
                        break;

                    default:
                        System.out.println("Opción inválida.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número válido.");
            }

        } while (opcion != 7);

        scanner.close();
    }
}
