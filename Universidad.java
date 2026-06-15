package logico;

import java.io.*;
import java.util.ArrayList;

import static logico.Persona.formateador;

public class Universidad {
    private static int  id = 0;
    private ArrayList<Estudiante> estudiantes;
    private static final String ARCHIVO_DATOS = "Universidad.dat";
    private static Universidad universidad = null;

    public Universidad() {
        this.estudiantes = new ArrayList<>();
    }

    public Universidad(ArrayList<Estudiante> estudiantes) {
        this.estudiantes = estudiantes;
    }

    public ArrayList<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public void setEstudiantes(ArrayList<Estudiante> estudiantes) {
        this.estudiantes = estudiantes;
    }

    public static int getId() {
        return id;
    }

    public static void setId(int id) {
        Universidad.id = id;
    }

    public static Universidad getInstance() {
        if (universidad == null) {
            universidad = cargarDatos();
        }
        return universidad;
    }

    public static Universidad cargarDatos(){
        File archivo = new File(ARCHIVO_DATOS);
        if(!archivo.exists()){
            return new Universidad();
        }
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO_DATOS))){
            int id = ois.readInt();
            ArrayList<Estudiante> estudiantes1 = (ArrayList<Estudiante>) ois.readObject();

            Universidad uni = new Universidad();
            uni.setEstudiantes(estudiantes1);
            uni.setId(id);

            return uni;

        } catch(IOException | ClassNotFoundException e){
            System.err.println("Error al cargar los datos, se creara una nueva instancia: " + e.getMessage());
            return new Universidad();
        }
    }

    public void guardarDatos(){
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO_DATOS))){
            oos.writeInt(id);
            oos.writeObject(estudiantes);
        }
        catch (IOException e) {
            System.err.println("Error al guardar los datos: " + e.getMessage());
        }
    }

    public boolean AgregarEstudiante(String cedula, String nombre, String apellidos, String email, String telefono, String fechaNacimiento, float indice){
        boolean realizado=false;
        id++;
        String nuevaMatricula = String.format("%08d", id);
        Estudiante e = new Estudiante(cedula,nombre,apellidos,email,telefono,fechaNacimiento,nuevaMatricula,indice);
        if(e != null){
            this.estudiantes.add(e);
            realizado=true;
            return realizado;
        }
        else {
            --id;
            return realizado;
        }
    }

    public boolean EliminarEstudiante(String matricula){
        boolean realizado=false;
        Estudiante e = BuscarEstudiantePorMatricula( matricula);
        if(e != null){
            estudiantes.remove(e);
            realizado=true;
            return realizado;
        }
        return realizado;
    }

    public boolean ActualizarEstudiante(Estudiante preAct, Estudiante postAct){
        if (preAct == null || postAct == null) {
            return false;
        }

        preAct.setCedula(postAct.getCedula());
        preAct.setNombre(postAct.getNombre());
        preAct.setApellidos(postAct.getApellidos());
        preAct.setEmail(postAct.getEmail());
        preAct.setTelefono(postAct.getTelefono());

        String fechaFormateada = postAct.getFechaNacimiento().format(formateador);
        preAct.setFechaNacimiento(fechaFormateada);

        preAct.setIndice(postAct.getIndice());

        return true;
    }

    public Estudiante BuscarEstudiantePorMatricula(String matricula){
        for (Estudiante estudiante : estudiantes) {
            if (estudiante.getMatricula().equals(matricula)) {
                return estudiante;
            }
        }
        return null;
    }

    public Estudiante BuscarEstudiantePorCedula(String cedula){
        for (Estudiante estudiante : estudiantes) {
            if (estudiante.getCedula().equals(cedula)) {
                return estudiante;
            }
        }
        return null;
    }
}
