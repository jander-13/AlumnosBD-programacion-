import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AlumnoBD2 {

    // Configuracion para la conexion
//    private static final String URL = "jdbc:mariadb://localhost:3307/empleadosprogramacion";
//    private static final String USER = "root";
//    private static final String PASSWORD = "10022006Jrc";


    public static void main(String[] args) {

        if (probarConexion()) {
            System.out.println("Funciona");
        } else {
            System.out.println("NO Funciona");
        }

       /* if (insertarAlumno("Javi", "Toledo", java.time.LocalDate.of(1982, 12, 25), "1º")) {
            System.out.println("Alumno insertado correctamente");
        } else {
            System.out.println("Error al insertar el alumno");
        }
        /*
        if (eliminarAlumno(1)) {
            System.out.println("Alumno eliminado correctamente");
        } else {
            System.out.println("Error al eliminar al alumno");
        }

        int filasActualizadas = modificarAlumno("1º", "2º");
        System.out.println("Se han actualizado " + filasActualizadas + " filas");
        */

        List<Alumno> todosAlumnos = listarAlumnos();
        System.out.println("Todos los alumnos de la base de datos");
        for (Alumno a : todosAlumnos) {
            System.out.println(a);
        }


        List<Alumno> alumnosPrimero = listarAlumnos("1º");
        System.out.println("\n\nTodos los alumnos de primero");
        for (Alumno a : alumnosPrimero) {
            System.out.println(a);
        }

        System.out.println("\n\nBúsqueda de un Alumno en concreto");
        Alumno a1 = buscarAlumno("Javi", "Toledo");
        if (a1 != null) {
            System.out.println(a1);
        } else {
            System.out.println("No se ha encontrado");
        }

        System.out.println("\n\nBúsqueda de un Alumno por id");
        Alumno a2 = buscarAlumno(3);
        if (a2 != null) {
            System.out.println(a2);
        } else {
            System.out.println("No se ha encontrado");
        }

        int insertados = AlumnoBD2.procesarFichero("alumnos.csv");
        System.out.println("Se han insertado " + insertados + " alumnos");


    }


    public static boolean probarConexion() {
        return GestorConexion.probarConexion();
    }


    /* Método para insertar un Alumno en la base de datos */
    public static boolean insertarAlumno(String n, String a, LocalDate f, String c) {

        String sql = "INSERT INTO alumno (nombre, apellido, fecha_nac, curso) VALUES (?, ?, ?, ?)";

        try (Connection conn = GestorConexion.obtenerConexion(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Sustituimos los valores que le pasaremos a la base de datos por los parámetros que tiene nuesro método
            pstmt.setString(1, n);
            pstmt.setString(2, a);
            pstmt.setDate(3, java.sql.Date.valueOf(f));
            pstmt.setString(4, c);


            // Ejecutamos la inserción
            int filasActualizadas = pstmt.executeUpdate();

            if (filasActualizadas > 0) {
                return true;
            }


        } catch (SQLException e) {
            System.out.println("Error en la base de datos");
        }
        return false;
    }

    /* Método para eliminar un Alumno en la base de datos */
    public static boolean eliminarAlumno(int id) {

        String sql = "DELETE FROM alumno WHERE id = ?";

        try (Connection conn = GestorConexion.obtenerConexion(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Sustituimos los valores que le pasaremos a la base de datos por los parámetros que tiene nuesro método
            pstmt.setInt(1, id);

            // Ejecutamos la inserción
            int filasActualizadas = pstmt.executeUpdate();

            if (filasActualizadas > 0) {
                return true;
            }


        } catch (SQLException e) {
            System.out.println("Error en la base de datos");
        }
        return false;
    }


    /* Método que modifica los alumnos en la base de datos */
    public static int modificarAlumno(String cursoNuevo, String cursoOriginal) {

        String sql = "UPDATE alumno SET curso = ? WHERE curso = ?";


        try (Connection conn = GestorConexion.obtenerConexion(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, cursoNuevo);

            pstmt.setString(2, cursoOriginal);


            // Ejecutamos la inserción
            int filasActualizadas = pstmt.executeUpdate();

            if (filasActualizadas > 0) {
                return filasActualizadas;
            }

        } catch (SQLException e) {
            System.out.println("Error en la base de datos");
        }
        return 0;
    }

    public static List<Alumno> listarAlumnos() {
        List<Alumno> lista = new ArrayList<>();

        String sql = "SELECT * FROM alumno";

        try (Connection conn = GestorConexion.obtenerConexion(); PreparedStatement pstmt = conn.prepareStatement(sql); ResultSet rs = pstmt.executeQuery()) {

            // Recorremos el ResultSet que hemos obtenido de la  base de datos
            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String apellido = rs.getString("apellidos");
                LocalDate fechaNac = rs.getDate("fecha_nac").toLocalDate();
                String curso = rs.getString("curso");

                // Instancio un objeto de la clase Alumno
                Alumno alu = new Alumno(id, nombre, apellido, fechaNac, curso);

                // Añado el objeto recién instanciado a la lista de alumnos
                lista.add(alu);
            }
        } catch (SQLException e) {
            System.out.println("Error en la base de datos");
        }

        return lista;
    }


    public static List<Alumno> listarAlumnos(String curso) {
        List<Alumno> lista = new ArrayList<>();

        String sql = "SELECT * FROM alumno WHERE curso = ?";

        try (Connection conn = GestorConexion.obtenerConexion(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, curso);

            try (ResultSet rs = pstmt.executeQuery()) {

                // Recorremos el ResultSet que hemos obtenido de la  base de datos
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String nombre = rs.getString("nombre");
                    String apellido = rs.getString("apellidos");
                    LocalDate fechaNac = rs.getDate("fecha_nac").toLocalDate();

                    // Instancio un objeto de la clase Alumno
                    Alumno alu = new Alumno(id, nombre, apellido, fechaNac, curso);

                    // Añado el objeto recién instanciado a la lista de alumnos
                    lista.add(alu);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error en la base de datos");
        }

        return lista;
    }


    public static Alumno buscarAlumno(String n, String a) {

        String sql = "SELECT * FROM alumno WHERE nombre = ? AND apellidos = ?";

        try (Connection conn = GestorConexion.obtenerConexion(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, n);
            pstmt.setString(2, a);

            try (ResultSet rs = pstmt.executeQuery()) {

                // Recorremos el ResultSet que hemos obtenido de la  base de datos
                if (rs.next()) {
                    int id = rs.getInt("id");
                    String nombre = rs.getString("nombre");
                    String apellido = rs.getString("apellidos");
                    LocalDate fechaNac = rs.getDate("fecha_nac").toLocalDate();
                    String curso = rs.getString("curso");

                    // Instancio un objeto de la clase Alumno
                    Alumno alu = new Alumno(id, nombre, apellido, fechaNac, curso);
                    return alu;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar el alumno");
        }

        return null;
    }


    public static Alumno buscarAlumno(int i) {

        String sql = "SELECT * FROM alumno WHERE id = ? ";

        try (Connection conn = GestorConexion.obtenerConexion(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, i);

            try (ResultSet rs = pstmt.executeQuery()) {

                // Recorremos el ResultSet que hemos obtenido de la  base de datos
                if (rs.next()) {
                    int id = rs.getInt("id");
                    String nombre = rs.getString("nombre");
                    String apellido = rs.getString("apellidos");
                    LocalDate fechaNac = rs.getDate("fecha_nac").toLocalDate();
                    String curso = rs.getString("curso");

                    // Instancio un objeto de la clase Alumno
                    Alumno alu = new Alumno(id, nombre, apellido, fechaNac, curso);
                    return alu;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar el alumno");
        }

        return null;
    }

    public static int procesarFichero (String ruta){

        String sql = "INSERT INTO alumno (nombre, apellido, fecha_nac, curso) VALUES (?, ?, ?, ?)";
        int lineasActualizadas = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(ruta))){
            String linea;


            try (Connection conn = GestorConexion.obtenerConexion(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
                while ((linea = br.readLine()) != null) {
                    String[] datos = linea.split(",");

                    if (datos.length == 4) {
                        try {
                            pstmt.setString(1, datos[0]);
                            pstmt.setString(2, datos[1]);

                            String fechaStr = datos[2];
                            LocalDate fechaJava = LocalDate.parse(fechaStr);
                            pstmt.setDate(3, java.sql.Date.valueOf(fechaJava));

                            pstmt.setString(4, datos[3]);

                            lineasActualizadas += pstmt.executeUpdate();

                        } catch (NumberFormatException | SQLException e) {
                            System.out.println("Error al procesar el fichero");
                        }
                    }
                }
                System.out.println("Proceso finalizado con exito");
            }
        } catch (IOException | SQLException e) {
            System.out.println("Error al procesar el fichero" +  e.getMessage());
        }
        return lineasActualizadas;
    }


}
