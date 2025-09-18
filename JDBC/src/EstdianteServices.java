import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class EstudianteServices {

    // Insertar un estudiante con valores fijos (ejemplo)
    public void insertarEstudiante(Connection conn) throws SQLException {
        String sql = "INSERT INTO Estudiantes (nombre, apellido, correo, edad, estado_civil) " +
                     "VALUES ('Jim', 'Carrey', 'jim@mail.com', 30, 'CASADO')";
        var stm = conn.prepareStatement(sql);
        int rs = stm.executeUpdate();
        if (rs > 0) {
            System.out.println("Registro insertado de forma correcta");
        } else {
            System.out.println("Error en inserción");
        }
    }

    // Insertar estudiante con valores ingresados por teclado
    public void insertarEstudianteConValores(Connection conn) throws SQLException {
        Scanner in = new Scanner(System.in);

        System.out.println("Digite nombre del estudiante: ");
        String nombre = in.nextLine();
        System.out.println("Digite apellido del estudiante: ");
        String apellido = in.nextLine();
        System.out.println("Digite correo del estudiante: ");
        String correo = in.nextLine();
        System.out.println("Digite edad del estudiante: ");
        int edad = in.nextInt();
        in.nextLine(); // limpiar buffer
        System.out.println("Digite estado civil (SOLTERO, CASADO, VIUDO, UNION_LIBRE, DIVORCIADO): ");
        String estadoCivil = in.nextLine();

        String sql = "INSERT INTO Estudiantes (nombre, apellido, correo, edad, estado_civil) VALUES (?,?,?,?,?)";
        var stm = conn.prepareStatement(sql);
        stm.setString(1, nombre);
        stm.setString(2, apellido);
        stm.setString(3, correo);
        stm.setInt(4, edad);
        stm.setString(5, estadoCivil);

        int rs = stm.executeUpdate();
        if (rs > 0) {
            System.out.println("Registro insertado de forma correcta");
        } else {
            System.out.println("Fallo en la inserción");
        }
    }

    // Consultar todos los estudiantes
    public void obtenerEstudiantes(Connection conn) throws SQLException {
        String sql = "SELECT * FROM Estudiantes";
        var stm = conn.prepareStatement(sql);
        ResultSet rs = stm.executeQuery();

        while (rs.next()) {
            int id = rs.getInt("id");
            String nombre = rs.getString("nombre");
            String apellido = rs.getString("apellido");
            String correo = rs.getString("correo");
            int edad = rs.getInt("edad");
            String estadoCivil = rs.getString("estado_civil");

            System.out.println(String.format(
                "ID: %d | %s %s | %s | %d años | Estado civil: %s",
                id, nombre, apellido, correo, edad, estadoCivil
            ));
        }
        System.out.println("Consulta finalizada.");
    }

    // Consultar estudiante por correo
    public void obtenerEstudiantePorCorreo(Connection conn, String correo) throws SQLException {
        String sql = "SELECT * FROM Estudiantes WHERE correo = ?";
        var stm = conn.prepareStatement(sql);
        stm.setString(1, correo);
        ResultSet rs = stm.executeQuery();

        if (rs.next()) {
            System.out.println("Estudiante encontrado: " +
                    rs.getString("nombre") + " " +
                    rs.getString("apellido") + ", " +
                    rs.getInt("edad") + " años, Estado civil: " +
                    rs.getString("estado_civil"));
        } else {
            System.out.println("No existe estudiante con ese correo.");
        }
    }

    // Actualizar estudiante (nombre, apellido, edad, estado civil)
    public void actualizarEstudiante(Connection conn) throws SQLException {
        Scanner in = new Scanner(System.in);

        System.out.println("Digite ID del estudiante a actualizar: ");
        int id = in.nextInt();
        in.nextLine();

        System.out.println("Nuevo nombre: ");
        String nombre = in.nextLine();
        System.out.println("Nuevo apellido: ");
        String apellido = in.nextLine();
        System.out.println("Nueva edad: ");
        int edad = in.nextInt();
        in.nextLine();
        System.out.println("Nuevo estado civil: ");
        String estadoCivil = in.nextLine();

        String sql = "UPDATE Estudiantes SET nombre=?, apellido=?, edad=?, estado_civil=? WHERE id=?";
        var stm = conn.prepareStatement(sql);
        stm.setString(1, nombre);
        stm.setString(2, apellido);
        stm.setInt(3, edad);
        stm.setString(4, estadoCivil);
        stm.setInt(5, id);

        int rs = stm.executeUpdate();
        if (rs > 0) {
            System.out.println("Registro actualizado correctamente");
        } else {
            System.out.println("No se encontró estudiante con ese ID");
        }
    }

    // Eliminar estudiante
    public void eliminarEstudiante(Connection conn) throws SQLException {
        Scanner in = new Scanner(System.in);
        System.out.println("Digite ID del estudiante a eliminar: ");
        int id = in.nextInt();

        String sql = "DELETE FROM Estudiantes WHERE id=?";
        var stm = conn.prepareStatement(sql);
        stm.setInt(1, id);

        int rs = stm.executeUpdate();
        if (rs > 0) {
            System.out.println("Registro eliminado correctamente");
        } else {
            System.out.println("No se encontró estudiante con ese ID");
        }
    }
}
