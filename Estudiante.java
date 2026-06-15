package logico;

public class Estudiante extends Persona{
    private String matricula;
    private float indice;

    public Estudiante(String cedula, String nombre, String apellidos, String email, String telefono, String fechaNacimiento, String matricula, float indice) {
        super(cedula, nombre, apellidos, email, telefono, fechaNacimiento);
        this.matricula = matricula;
        this.indice = indice;
    }

    public Estudiante(String matricula, float indice) {
        this.matricula = matricula;
        this.indice = indice;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public float getIndice() {
        return indice;
    }

    public void setIndice(float indice) {
        this.indice = indice;
    }
}
