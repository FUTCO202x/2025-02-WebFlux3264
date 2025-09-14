/* ESNNEIDER JOSE MATOS SILGADO 
 * RODOLFO JOSE AFANDOR RICARDO
 */

import java.sql.Connection;
import java.sql.DriverManager;


public class App {
    static String url = "jdbc:mysql://localhost:3306/taller_electivaii";
    static String userName = "root";
    static String password = "Es28Matos";

    public static void main(String[] args) throws Exception {
        try (Connection conn = DriverManager.getConnection(url, userName, password)){
            EstudiantesServices estudiantesServices = new EstudiantesServices();

            boolean entrada = true;
            while (entrada) {
                int op = estudiantesServices.menu();
                switch (op) {
                    case 1:
                        estudiantesServices.crearEstudiante(conn);
                        break;
                    case 2:
                        estudiantesServices.actualizarEstudiante(conn);
                        break;
                    case 3:
                        estudiantesServices.eliminarEstudiante(conn);
                        break;
                    case 4:
                        estudiantesServices.consultarTodosEstudiantes(conn);
                        break;
                    case 5:
                        estudiantesServices.consultarEstudiantePorEmail(conn);
                        break;
                    case 6:
                        estudiantesServices.cerrarConexion(conn);
                        entrada = false;
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                        break;
                }
            }
        } catch (Exception e) {
           System.out.println(e.getMessage());
        }

    }  
}