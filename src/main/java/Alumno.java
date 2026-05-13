import java.time.LocalDate;

public class Alumno {
    int id;
    String nombre;
    String apellido;
    LocalDate fecha_Nac;;
    String curso;

    public Alumno(String nombre, String apellido, LocalDate fecha_Nac, String curso) {

        this.nombre = nombre;
        this.apellido = apellido;
        this.fecha_Nac = fecha_Nac;;
        this.curso = curso;
    }

    public Alumno(int id, String nombre, String apellido, LocalDate fecha_Nac, String curso) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.fecha_Nac = fecha_Nac;;
        this.curso = curso;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public LocalDate getFecha_Nac() {
        return fecha_Nac;
    }

    public void setFecha_Nac(LocalDate fecha_Nac) {
        this.fecha_Nac = fecha_Nac;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    @Override
    public String toString() {
        return "Alumno: " + nombre + " " + apellido + " " + fecha_Nac + " " + curso;
    }
}
