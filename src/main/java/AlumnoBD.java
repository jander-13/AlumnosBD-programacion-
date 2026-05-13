import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AlumnoBD {

    // Configuracion para la conexion
//    private static final String URL = "jdbc:mariadb://localhost:3307/empleadosprogramacion";
//    private static final String USER = "root";
//    private static final String PASSWORD = "10022006Jrc";


    public static void main(String[] args) {
            if (probarConexion()) {
                System.out.println("Funciona");
            } else {
                System.out.println("NO funciona");
            }

            Alumno alumno = new Alumno("Martin", "Morales", LocalDate.of(2005, 11, 23), "DAM");
            if (insertarAlumno(alumno)) {
                System.out.println("Alumno añadido con exito.");
            } else {
                System.out.println("No se ha podido añadir el alumno.");
            }

            List<Alumno> todosAlumnos = ListarAlumnos();
            System.out.println("Todos los alumnos de la base de datos:");
            for (Alumno a : todosAlumnos) {
                System.out.println(a);
            }

            List<Alumno> alumnosPrimero = ListarAlumnos("DAM");
            System.out.println("\n\nTodos los alumnos de DAM:");
            for (Alumno a : alumnosPrimero) {
                System.out.println(a);
            }
    }

    public static boolean probarConexion() {
        return GestorConexion.probarConexion();
    }

    /* Metodo para insertar un Alumno en la base de datos  */
    public static boolean insertarAlumno(Alumno alumno) {
        String sql = "INSERT INTO Alumno (nombre, apellido, fecha_nac, curso) VALUES (?, ?, ?, ?)";

        try (Connection conn  = GestorConexion.obtenerConexion(); PreparedStatement pstmt = conn.prepareStatement(sql)){

            // Sustituimos los valores que le pasaremos a la base de datos por los parametros que tiene nuestro metodo
            pstmt.setString(1, alumno.getNombre());
            pstmt.setString(2, alumno.getApellido());
            pstmt.setDate(3, Date.valueOf(alumno.getFecha_Nac()));
            pstmt.setString(4, alumno.getCurso());

            // Ejecutamos la insercion
            int filasActualizadas = pstmt.executeUpdate();

            if (filasActualizadas > 0) {
                return true;
            }

        } catch (SQLException e){
            System.out.println("Error en la base de datos");
        }
        return false;

    }

    /* Metodo para eliminar un Alumno en la base de datos*/
    public static boolean eliminarAlumnos (int idAlumno) {
        String sql = "DELETE FROM alumno WHERE id = ?";

        try (Connection conn  = GestorConexion.obtenerConexion(); PreparedStatement pstmt = conn.prepareStatement(sql)){

            // Sustituimos los valores que le pasaremos a la base de datos por los parametros que tiene nuestro metodo
            pstmt.setString(1, String.valueOf(idAlumno));


            // Ejecutamos la eliminacion
            int filasActualizadas = pstmt.executeUpdate();

            if (filasActualizadas > 0) {
                return true;
            }

        } catch (SQLException e){
            System.out.println("Error en la base de datos");
        }
        return false;
    }

    /* Metodo para modificar los Alumnos en la base de datos */
    public static int modificarAlumnos (String cursoOriginal, String cursoNuevo) {
        String sql = "UPDATE Alumno SET curso = ? WHERE curso = ?";

        try (Connection conn = GestorConexion.obtenerConexion(); PreparedStatement pstmt = conn.prepareStatement(sql)){

            pstmt.setString(1, cursoOriginal);
            pstmt.setString(2, cursoNuevo);

            // Ejecutamos la modificacion
            int filasActualizadas = pstmt.executeUpdate();

            if (filasActualizadas > 0) {
                return filasActualizadas;
            }

        } catch (SQLException e){
            System.out.println("Error en la base de datos");
        }
        return 0;
    }

    public static List<Alumno> ListarAlumnos(String curso) { {
        List<String> listaAlumnos = new ArrayList<>();

        String sql = "SELECT * FROM Alumno WHERE curso = ?";



        try (Connection conn = GestorConexion.obtenerConexion(); PreparedStatement pstmt = conn.prepareStatement(sql); ResultSet rs = pstmt.executeQuery()) {

            pstmt.setString(1, curso);

            try (ResultSet rs = ) {}

            // Recorremos el ResultSet que hemos obtenido de la base de datos
            while (rs.next()){
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String apellido = rs.getString("apellido");
                LocalDate fecha_nac = rs.getDate("fecha_nac").toLocalDate();

                Alumno alu = new Alumno(id, nombre, apellido, fecha_nac, curso);

                listaAlumnos.add(alu.toString());
            }

        } catch (SQLException e) {
            System.out.println("Error al recuperar la lista de alumnos" + e.getMessage());

        }
        return listaAlumnos;
    }

    public static Alumno buscarAlumno (String nombre, String apellido){
        
    }








}
