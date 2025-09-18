import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

public class App {

    private static final String url = "jdbc:mysql://localhost:3306/tallerjdbc?useSSL=false&serverTimezone=UTC";
    private static final String user = "root";
    private static final String password = "root";

    public static void main(String[] args) {
        try (Connection connection = DriverManager.getConnection(url, user, password);
             Scanner scanner = new Scanner(System.in)) {

            EstudianteService estudianteService = new EstudianteService(scanner);

            boolean continuar = true;
            while (continuar) {
                System.out.println("\n=== MENU PRINCIPAL ==="
                        + "\n1. Insertar estudiante"
                        + "\n2. Actualizar estudiante"
                        + "\n3. Eliminar estudiante"
                        + "\n4. Consultar todos los estudiantes"
                        + "\n5. Consultar estudiante por email"
                        + "\n6. Salir"
                        + "\nRespuesta: ");

                int opcion = scanner.nextInt();
                scanner.nextLine(); 

                switch (opcion) {
                    case 1 -> estudianteService.insertarEstudiante(connection);
                    case 2 -> estudianteService.actualizarEstudiante(connection);
                    case 3 -> estudianteService.eliminarEstudiante(connection);
                    case 4 -> estudianteService.consultarEstudiantes(connection);
                    case 5 -> estudianteService.consultarEstudiantePorEmail(connection);
                    case 6 -> {
                        System.out.println("Saliendo, gracias por usar el programa!");
                        continuar = false;
                    }
                    default -> System.out.println("Opción inválida, intente de nuevo.");
                }
            }

        } catch (Exception e) {
            System.err.println(" Error: " + e.getMessage());
        }
    }
}
