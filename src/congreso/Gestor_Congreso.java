package congreso;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.TreeSet;

public class Gestor_Congreso {
    TreeSet<Asistentes> lista=new TreeSet<>();
    public boolean registrarAsistente(Asistentes c){
        return lista.add(c);
    }
    public void mostrarAsistente(){
        System.out.println("Lista de asistentes: ");
        if (lista.isEmpty()) {
            System.out.println("\tNo hay asistentes registrados");
        }
        else {
            for (Asistentes c : lista) {
                System.out.println("\t" + c);
            }
        }
    }
    public String mostrarEstadisticas(){
        return "Total asistentes: " + contarAsistentes() + "\n" +
                "Estudiantes: " + contarEstudiantes() + "\n" +
                "Profesionales: " + contarProfesionales() + "\n" +
                "Ponentes: " + contarPonentes();
    }
    public Asistentes buscarPorDni(String dni){
        for(Asistentes c: lista){
            if(c.getDni().equalsIgnoreCase(dni)){
                return c;
            }
        }
        return null;
    }
    public boolean eliminarPorDni(String dni){
        Asistentes c = buscarPorDni(dni);
        if(c!=null){
            return lista.remove(c);
        }
        else{
            return false;
        }
    }
    public void mostrarAsistentesAntes(LocalDateTime fecha){
        DateTimeFormatter f = DateTimeFormatter.ofPattern(("dd/MM/yyyy:HH:mm:ss"));
        System.out.println("Asistentes registrados antes de: " + fecha.format(f));
        for(Asistentes c:lista){
            if(c.getFecha_hora().isBefore(fecha)){
                System.out.println("\t" + c);
            }
        }
    }
    public void mostrarOrdenadoApellido(){
        if(lista.isEmpty()){
            System.out.println("NO hay asistentes");
        }
        else {
            TreeSet<Asistentes> ordenadoPorApellido = new TreeSet<>(new ComparadorApellidos());
            ordenadoPorApellido.addAll(lista);
            System.out.println("Asistentes ordenador por apellidos: ");
            for (Asistentes c : ordenadoPorApellido) {
                System.out.println("\t" + c);
            }
        }
    }
    public void mostrarOrdenadoNombre(){
        if(lista.isEmpty()){
            System.out.println("NO hay asistentes");
        }
        else {
            TreeSet<Asistentes> ordenadoPorNombre = new TreeSet<>(new ComparadorNombre());
            ordenadoPorNombre.addAll(lista);
            System.out.println("Asistentes ordenador por nombre: ");
            for (Asistentes c : ordenadoPorNombre) {
                System.out.println("\t" + c);
            }
        }
    }
    public void mostrarOrdenadoFecha(){
        if(lista.isEmpty()){
            System.out.println("NO hay asistentes");
        }
        else {
            System.out.println("Asistentes ordenador por fecha: ");
            for(Asistentes c: lista){
                System.out.println("\t" + c);
            }
        }
    }

    public int contarAsistentes(){
        return lista.size();
    }
    public int contarEstudiantes(){
        int count=0;
        for(Asistentes c:lista){
            if(c instanceof Estudiantes){
                count++;
            }
        }
        return count;
    }
    public int contarProfesionales(){
        int count=0;
        for(Asistentes c:lista){
            if(c instanceof Profesionales){
                count++;
            }
        }
        return count;
    }
    public int contarPonentes(){
        int count=0;
        for(Asistentes c:lista){
            if(c instanceof Ponentes){
                count++;
            }
        }
        return count;
    }
}