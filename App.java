import java.sql.*;
import java.util.Scanner;

public class App {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("\n------ SISTEMA DE NOTAS ------");

        try (Connection connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bdnotas",
                "root",
                "Abcd1234*")) {

                System.out.println("¡Conexión a Base de Datos UMG exitosa!");

            int opcion;

          do {
                System.out.println("\n1. Ingresar Alumno");
                System.out.println("2. Listar Alumnos");
                System.out.println("3. Buscar Alumno");
                System.out.println("4. Eliminar Alumno");
                System.out.println("5. Salir");
                System.out.println();
                System.out.print("Opción: ");

                opcion = sc.nextInt();
                sc.nextLine();

                switch (opcion) {

                    case 1:

                        System.out.print("Carnet: ");
                        String carnet = sc.nextLine();

                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine();

                        System.out.print("Apellido: ");
                        String apellido = sc.nextLine();

                        System.out.print("Sección: ");
                        String seccion = sc.nextLine();

                        System.out.print("Nota: ");
                        double nota = sc.nextDouble();
                        sc.nextLine();

                        String insertar = "INSERT INTO info_estudiantes(carnet,nombre,apellido,seccion,nota) VALUES(?,?,?,?,?)";

                        PreparedStatement ps = connection.prepareStatement(insertar);

                        ps.setString(1, carnet);
                        ps.setString(2, nombre);
                        ps.setString(3, apellido);
                        ps.setString(4, seccion);
                        ps.setDouble(5, nota);

                        ps.executeUpdate();

                        System.out.println("Alumno agregado");
                        break;

                    case 2:

                        Statement st = connection.createStatement();

                        ResultSet rs = st.executeQuery("SELECT * FROM info_estudiantes");

                        while (rs.next()) {

                            System.out.println("\nCarnet: " + rs.getString("carnet"));
                            System.out.println("Nombre: " + rs.getString("nombre"));
                            System.out.println("Apellido: " + rs.getString("apellido"));
                            System.out.println("Sección: " + rs.getString("seccion"));
                            System.out.println("Nota: " + rs.getDouble("nota"));
                        }

                        break;

                    case 3:

                        System.out.print("Ingrese carnet: ");
                        String buscar = sc.nextLine();

                        PreparedStatement buscarAlumno = connection.prepareStatement(
                                "SELECT * FROM info_estudiantes WHERE carnet=?");

                        buscarAlumno.setString(1, buscar);

                        ResultSet resultado = buscarAlumno.executeQuery();

                        if (resultado.next()) {

                            System.out.println("Nombre: " + resultado.getString("nombre"));
                            System.out.println("Nota: " + resultado.getDouble("nota"));

                        } else {

                            System.out.println("Alumno no encontrado");
                        }

                        break;

                    case 4:

                        System.out.print("Carnet a eliminar: ");
                        String eliminar = sc.nextLine();

                        PreparedStatement eliminarAlumno = connection.prepareStatement(
                                "DELETE FROM info_estudiantes WHERE carnet=?");

                        eliminarAlumno.setString(1, eliminar);

                        eliminarAlumno.executeUpdate();

                        System.out.println("Alumno eliminado");

                        break;

                    case 5:

                        System.out.println("Saliendo...");
                        break;

                    default:

                        System.out.println("Opción inválida");
                }

            } while (opcion != 5);

        } catch (SQLException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}