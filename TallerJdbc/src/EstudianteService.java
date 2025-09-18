import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class EstudianteService {

    private final Scanner scanner;

    public EstudianteService(Scanner scanner) {
        this.scanner = scanner;
    }

    public void insertarEstudiante(Connection connection) throws SQLException {
        Estudiante estudiante = new Estudiante();

        System.out.println("\t=== Insertar nuevo estudiante ===");
        System.out.print("Nombre: ");
        estudiante.setNombre(scanner.nextLine());

        System.out.print("Apellido: ");
        estudiante.setApellido(scanner.nextLine());

        System.out.print("Correo: ");
        estudiante.setCorreo(scanner.nextLine());

        System.out.print("Edad: ");
        estudiante.setEdad(scanner.nextInt());
        scanner.nextLine();

        System.out.println("Seleccione estado civil:"
                + "\n1. Soltero"
                + "\n2. Casado"
                + "\n3. Divorciado"
                + "\n4. Viudo"
                + "\nRespuesta: ");
        int opcion = scanner.nextInt();
        scanner.nextLine();

        switch (opcion) {
            case 1 -> estudiante.setEstadoCivil(EstadoCivil.SOLTERO);
            case 2 -> estudiante.setEstadoCivil(EstadoCivil.CASADO);
            case 3 -> estudiante.setEstadoCivil(EstadoCivil.DIVORCIADO);
            case 4 -> estudiante.setEstadoCivil(EstadoCivil.VIUDO);
            default -> {
                System.out.println("Opción inválida, se asigna SOLTERO por defecto.");
                estudiante.setEstadoCivil(EstadoCivil.SOLTERO);
            }
        }

        String sql = "INSERT INTO Estudiante(nombre, apellido, correo, edad, estadoCivil) VALUES (?,?,?,?,?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, estudiante.getNombre());
            ps.setString(2, estudiante.getApellido());
            ps.setString(3, estudiante.getCorreo());
            ps.setInt(4, estudiante.getEdad());
            ps.setString(5, estudiante.getEstadoCivil().name());

            int filas = ps.executeUpdate();
            System.out.println(filas > 0 ? "Estudiante registrado: " + estudiante
                    : "No se pudo registrar el estudiante");
        }
    }

    public void actualizarEstudiante(Connection connection) throws SQLException {
        Estudiante estudiante = new Estudiante();

        System.out.print("Ingrese el ID del estudiante a actualizar: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Nuevo nombre: ");
        estudiante.setNombre(scanner.nextLine());

        System.out.print("Nuevo apellido: ");
        estudiante.setApellido(scanner.nextLine());

        System.out.print("Nueva edad: ");
        estudiante.setEdad(scanner.nextInt());
        scanner.nextLine();

        System.out.println("Seleccione estado civil:"
                + "\n1. Soltero"
                + "\n2. Casado"
                + "\n3. Divorciado"
                + "\n4. Viudo"
                + "\nRespuesta: ");
        int opcion = scanner.nextInt();
        scanner.nextLine();

        switch (opcion) {
            case 1 -> estudiante.setEstadoCivil(EstadoCivil.SOLTERO);
            case 2 -> estudiante.setEstadoCivil(EstadoCivil.CASADO);
            case 3 -> estudiante.setEstadoCivil(EstadoCivil.DIVORCIADO);
            case 4 -> estudiante.setEstadoCivil(EstadoCivil.VIUDO);
        }

        String sql = "UPDATE Estudiante SET nombre=?, apellido=?, edad=?, estadoCivil=? WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, estudiante.getNombre());
            ps.setString(2, estudiante.getApellido());
            ps.setInt(3, estudiante.getEdad());
            ps.setString(4, estudiante.getEstadoCivil().name());
            ps.setInt(5, id);

            int filas = ps.executeUpdate();
            System.out.println(filas > 0 ? "Estudiante actualizado: " + estudiante
                    : "No se pudo actualizar el estudiante");
        }
    }

    public void eliminarEstudiante(Connection connection) throws SQLException {
        System.out.print("Ingrese el ID del estudiante a eliminar: ");
        int id = scanner.nextInt();

        String sql = "DELETE FROM Estudiante WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            int filas = ps.executeUpdate();
            System.out.println(filas > 0 ? "Estudiante eliminado!"
                    : "No se pudo eliminar el estudiante");
        }
    }

    public void consultarEstudiantes(Connection connection) throws SQLException {
        String sql = "SELECT * FROM Estudiante";
        try (PreparedStatement ps = connection.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                imprimirEstudiante(rs);
            }
        }
    }

    public void consultarEstudiantePorEmail(Connection connection) throws SQLException {
        System.out.print("Ingrese el correo del estudiante a buscar: ");
        String correoBuscado = scanner.nextLine();

        String sql = "SELECT * FROM Estudiante WHERE correo=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, correoBuscado);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    imprimirEstudiante(rs);
                } else {
                    System.out.println(" No se encontró ningún estudiante con ese correo.");
                }
            }
        }
    }

    private void imprimirEstudiante(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String nombre = rs.getString("nombre");
        String apellido = rs.getString("apellido");
        String correo = rs.getString("correo");
        int edad = rs.getInt("edad");
        String estadoCivil = rs.getString("estadoCivil");

        System.out.printf("ID: %d | %s %s | Correo: %s | Edad: %d | Estado civil: %s%n",
                id, nombre, apellido, correo, edad, estadoCivil);
    }
}
