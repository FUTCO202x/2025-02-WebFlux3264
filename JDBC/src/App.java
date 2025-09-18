import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

public class App {
    static String url = "jdbc:mysql://localhost:3306/colegio"; // usa la BD que creaste
    static String userName = "root";
    static String password = "Pass_123";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(url, userName, password)) {
            EstudianteServices estudianteServices = new EstudianteServices();
            Scanner sc = new Scanner(System.in);
            int opcion;

            do {
                System.out.println("\n===== MENÚ ESTUDIANTES =====");
                System.out.println("1. Insertar Estudiante");
                System.out.println("2. Actualizar Estudiante");
                System.out.println("3. Eliminar Estudiante");
                System.out.println("4. Consultar todos los Estudiantes");
                System.out.println("5. Consultar Estudiante por correo");
                System.out.println("6. Salir");
                System.out.print("Seleccione una opción: ");
                opcion = sc.nextInt();
                sc.nextLine(); // limpiar buffer

                switch (opcion) {
                    case 1:
                        estudianteServices.insertarEstudianteConValores(conn);
                        break;
                    case 2:
                        estudianteServices.actualizarEstudiante(conn);
                        break;
                    case 3:
                        estudianteServices.eliminarEstudiante(conn);
                        break;
                    case 4:
                        estudianteServices.obtenerEstudiantes(conn);
                        break;
                    case 5:
                        System.out.print("Digite el correo a buscar: ");
                        String correo = sc.nextLine();
                        estudianteServices.obtenerEstudiantePorCorreo(conn, correo);
                        break;
                    case 6:
                        System.out.println("Saliendo del programa...");
                        break;
                    default:
                        System.out.println("Opción inválida. Intente de nuevo.");
                }

            } while (opcion != 6);

            sc.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
