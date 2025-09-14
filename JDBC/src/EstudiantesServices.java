import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class EstudiantesServices {
    private static final Scanner inser = new Scanner(System.in);



    public int menu() {

        System.out.println("----------------------------------------------------");
        System.out.println("Bienvenido al sistema de gestión de estudiantes");
        System.out.println("1. Incertar estudiante");
        System.out.println("2. Actualizar estudiante");
        System.out.println("3. Eliminar estudiante");
        System.out.println("4. Consultar todos los estudiantes");
        System.out.println("5. Consultar estudiante por email");
        System.out.println("6. Salir");
        System.out.print("Seleccione una opción: ");
        int op = Integer.parseInt(System.console().readLine());
        return op;
    }

    public void crearEstudiante(Connection conn) throws SQLException {


        System.out.print("Ingrese el nombre del estudiante: ");
        String nombre = inser.nextLine();
        System.out.print("Ingrese el apellido del estudiante: ");
        String apellido = inser.nextLine();
        System.out.print("Ingrese el correo del estudiante: ");
        String correo = inser.nextLine();
        System.out.print("Ingrese la edad del estudiante: ");
        int edad = Integer.parseInt(inser.nextLine());
        System.out.print("Ingrese el estado civil del estudiante (SOLTERO, CASADO, VIUDO, UNION_LIBRE, DIVORCIADO): ");
        String estadoCivil = inser.nextLine();

    
        String sql = "INSERT INTO estudiantes (nombre, apellido, correo, edad, estadoCivil) VALUES (?, ?, ?, ?, ?)";
        var stm = conn.prepareStatement(sql);
        stm.setString(1, nombre);
        stm.setString(2, apellido);
        stm.setString(3, correo);
        stm.setInt(4, edad);    
        stm.setString(5, estadoCivil);
        int rs = stm.executeUpdate();
        if (rs > 0) {

            System.out.println(" || Estudiante creado exitosamente. ||");
        } else {
            System.out.println(" || Error al crear el estudiante. ||");
        }
    }

    public void actualizarEstudiante(Connection conn) throws SQLException {

        System.out.print("Ingrese el ID del estudiante a actualizar: ");
        int idestudiantes = Integer.parseInt(inser.nextLine());
        System.out.print("Ingrese el nuevo nombre del estudiante: ");
        String nombre = inser.nextLine();
        System.out.print("Ingrese el nuevo apellido del estudiante: ");
        String apellido = inser.nextLine();
        System.out.print("Ingrese el nuevo correo del estudiante: ");
        String correo = inser.nextLine();
        System.out.print("Ingrese la nueva edad del estudiante: ");
        int edad = Integer.parseInt(inser.nextLine());
        System.out.print("Ingrese el nuevo estado civil del estudiante (SOLTERO, CASADO, VIUDO, UNION_LIBRE, DIVORCIADO): ");
        String estadoCivil = inser.nextLine();

        String sql = "UPDATE estudiantes SET nombre = ?, apellido = ?, correo = ?, edad = ?, estadoCivil = ? WHERE idestudiantes = ?";
        var stm = conn.prepareStatement(sql);
        stm.setString(1, nombre);
        stm.setString(2, apellido);
        stm.setString(3, correo);
        stm.setInt(4, edad);
        stm.setString(5, estadoCivil);
        stm.setInt(6, idestudiantes);
        int rs = stm.executeUpdate();
        if (rs > 0) {
            System.out.println(" || Estudiante actualizado exitosamente. ||");
        } else {
            System.out.println("|| Error al actualizar el estudiante. ||");
        }
    }

    public void eliminarEstudiante(Connection conn) throws SQLException {

        System.out.print("Ingrese el ID del estudiante a eliminar: ");
        int idestudiantes = Integer.parseInt(inser.nextLine());  

        String sql = "DELETE FROM estudiantes WHERE idestudiantes = ?";
        var stm = conn.prepareStatement(sql);
        stm.setInt(1, idestudiantes);
        int rs = stm.executeUpdate();
        if (rs > 0) {
            System.out.println("  || Estudiante eliminado exitosamente. ||");
        } else {
            System.out.println(" || Error al eliminar el estudiante. ||");
        }
        
    }
    
    public void consultarTodosEstudiantes(Connection conn) throws SQLException {
        
        String sql = "SELECT * FROM estudiantes";
        var stm = conn.prepareStatement(sql);
        var rs = stm.executeQuery();
        System.out.println("Lista de estudiantes:");
        while (rs.next()) {
            int idestudiantes = rs.getInt("idestudiantes");
            String nombre = rs.getString("nombre");
            String apellido = rs.getString("apellido");
            String correo = rs.getString("correo");
            int edad = rs.getInt("edad");
            String estadoCivil = rs.getString("estadoCivil");
            System.out.println(String.format("ID: %d, Nombre: %s, Apellido: %s, Correo: %s, Edad: %d, Estado Civil: %s", idestudiantes, nombre, apellido, correo, edad, estadoCivil));
        }
    }
    public void consultarEstudiantePorEmail(Connection conn) throws SQLException {
        System.out.print("Ingrese el correo del estudiante a consultar: ");
        String correo = inser.nextLine();

        String sql = "SELECT * FROM estudiantes WHERE correo = ?";
        var stm = conn.prepareStatement(sql);
        stm.setString(1, correo);
        var rs = stm.executeQuery();
        if (rs.next()) {
            System.out.println("ID: " + rs.getInt("idestudiantes") + ", Nombre: " + rs.getString("nombre") + ", Apellido: " + rs.getString("apellido") + ", Correo: " + rs.getString("correo") + ", Edad: " + rs.getInt("edad") + ", Estado Civil: " + rs.getString("estadoCivil"));
        } else {
            System.out.println("No se encontró ningún estudiante con ese correo.");
        }
    }

    public void cerrarConexion(Connection conn) {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
                System.out.println("Conexión cerrada.");
            }
        } catch (Exception e) {
        e.printStackTrace();
        } 
    } 
}

