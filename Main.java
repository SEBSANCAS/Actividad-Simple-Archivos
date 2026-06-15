package logico;

import java.util.Scanner;

public class Main {
    private static Universidad uni = Universidad.getInstance();
    private static Scanner sn = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.print("\nBIENVENIDO AL SISTEMA DE GESTION UNIVERSITARIO\n1.Agregar 2.Actualizar 3.Eliminar 4.Listar 5.Salir\nOpcion: ");
            String op = sn.nextLine();
            if (op.equals("1")){
                menuAgregar();
                uni.guardarDatos();
            }

            else if (op.equals("2")){
                menuActualizar();
                uni.guardarDatos();
            }

            else if (op.equals("3")) {
                System.out.print("Matricula: ");
                System.out.println(uni.EliminarEstudiante(sn.nextLine()) ? "Eliminado" : "No encontrado");
                uni.guardarDatos();
            }

            else if (op.equals("4")) {
                if(uni.getEstudiantes().size()==0){
                    System.out.print("No hay estudiantes registrados");
                }
                else{
                    for (Estudiante e : uni.getEstudiantes())
                        System.out.println("[" + e.getMatricula() + "] " + e.getNombre() + " - " + e.getIndice());
                }
            } else if (op.equals("5")) break;
        }
    }

    private static void menuAgregar() {
        System.out.println("\n--- AGREGAR ---");
        String c = pedir("Cedula (num): ", "num", ""), n = pedir("Nombre: ", "txt", ""), a = pedir("Apellidos: ", "txt", "");
        if (uni.BuscarEstudiantePorCedula(c) != null) { System.out.println("Cedula duplicada"); return; }
        String m = pedir("Email: ", "mail", ""), t = pedir("Telefono (num): ", "num", ""), f = pedir("Fecha (DD-MM-AAAA): ", "fec", "");
        float idx = Float.parseFloat(pedir("Indice (0-4): ", "idx", ""));
        System.out.println(uni.AgregarEstudiante(c, n, a, m, t, f, idx) ? "Agregado" : "Error");
    }

    private static void menuActualizar() {
        System.out.print("\nMatricula a actualizar: ");
        Estudiante e = uni.BuscarEstudiantePorMatricula(sn.nextLine());
        if (e == null) { System.out.println("No encontrado"); return; }

        System.out.println("[Enter para mantener actual]");
        String c = pedir("Cedula (" + e.getCedula() + "): ", "num", e.getCedula());
        String n = pedir("Nombre (" + e.getNombre() + "): ", "txt", e.getNombre());
        String a = pedir("Apellidos (" + e.getApellidos() + "): ", "txt", e.getApellidos());
        String m = pedir("Email (" + e.getEmail() + "): ", "mail", e.getEmail());
        String t = pedir("Telefono (" + e.getTelefono() + "): ", "num", e.getTelefono());
        String f = pedir("Fecha (" + e.getFechaNacimiento().format(Persona.formateador) + "): ", "fec", e.getFechaNacimiento().format(Persona.formateador));
        float idx = Float.parseFloat(pedir("Indice (" + e.getIndice() + "): ", "idx", String.valueOf(e.getIndice())));

        System.out.println(uni.ActualizarEstudiante(e, new Estudiante(c, n, a, m, t, f, e.getMatricula(), idx)) ? "Actualizado" : "Error");
    }

    private static String pedir(String msg, String tipo, String dflt) {
        while (true) {
            System.out.print(msg);
            String val = sn.nextLine().trim();
            if (val.isEmpty() && !dflt.isEmpty()) return dflt;

            boolean ok = !val.isEmpty() && (
                    tipo.equals("txt") && val.matches("^[a-zA-Z ]+$") ||
                            tipo.equals("num") && val.matches("^\\d+$") ||
                            tipo.equals("mail") && val.contains("@") && val.contains(".") ||
                            tipo.equals("fec") && val.matches("^\\d{2}-\\d{2}-\\d{4}$") ||
                            tipo.equals("idx") && val.matches("^[0-4](\\.\\d+)?$")
            );
            if (ok) return val;
            System.out.println("Dato invalido.");
        }
    }
}