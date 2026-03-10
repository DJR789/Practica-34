package congreso;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class App_Congreso {
    public static void mostrarMenu(){
        System.out.println("1) Registrar asistente");
        System.out.println("2) Mostrar asistentes registrados");
        System.out.println("3) Mostrar estadísticas");
        System.out.println("4) Buscar asistentes por DNI");
        System.out.println("5) Eliminar un asistente por DNI");
        System.out.println("6) Mostrar asistentes registrados antes de una fecha concreta");
        System.out.println("7) Mostrar asistentes ordenador por apellidos");
        System.out.println("8) Mostrar asistentes ordenados por nombre");
        System.out.println("9) Mostrar asistentes ordenados por fecha");
        System.out.println("10) Salir");
        System.out.print("Selecciona una opción: ");
    }
    public static void registrarAsistente(Gestor_Congreso gestor, Scanner in){
        String dni, nombre, apellidos, email;
        Asistentes aux;
        LocalDateTime fechaRegistro=LocalDateTime.now();
        int tipoAsistente;
        System.out.println("Introduce el DNI del asistente: ");
        dni=in.nextLine().trim();
        System.out.println("Introduce el nombre del asistente: ");
        nombre=in.nextLine().trim();
        System.out.println("Introduce ls apellidos del asistente: ");
        apellidos=in.nextLine().trim();
        System.out.println("Introduce el email del asistente: ");
        email=in.nextLine().trim();
        try{
            aux= new Asistentes(dni,nombre,apellidos,email,fechaRegistro);
            System.out.println("Seleccione el tipo de asistente");
            System.out.println("1) Estudiante");
            System.out.println("2) Profesional");
            System.out.println("3) Ponente");
            System.out.println("Seleccione una opción: ");
            tipoAsistente=Integer.parseInt(in.nextLine().trim());
            switch(tipoAsistente){
                case 1->{
                    String centro;
                    System.out.println("Introduce el centro educativo: ");
                    centro=in.nextLine().trim();
                    aux=new Estudiantes(dni,nombre,apellidos,email,fechaRegistro,centro);
                }
                case 2->{
                    String empresa,cargo;
                    System.out.println("Introduce la empresa: ");
                    empresa= in.nextLine().trim();
                    System.out.println("Introduce el cargo: ");
                    cargo=in.nextLine().trim();
                    aux=new Profesionales(dni,nombre,apellidos,email,fechaRegistro,empresa,cargo);
                }
                case 3->{
                    String especialidad;
                    System.out.println("Introduce la especialidad: ");
                    especialidad=in.nextLine().trim();
                    aux=new Ponentes(dni,nombre,apellidos,email,fechaRegistro,especialidad);
                }
            }
            gestor.registrarAsistente(aux);
            System.out.println("Asistente registrado correctamente.");
        }
        catch (EmailInvalidoException e){
            System.out.println("El email introducido no es válido");
        }
        catch (NumberFormatException nfe){
            System.out.println("Introduce una opción de asistente válida");
        }
    }
    public static void buscarAsistentePorDni(Gestor_Congreso gestor, Scanner in){
        System.out.print("Introduce el DNI a buscar: ");
        String dni = in.nextLine().trim();
        Asistentes asistente = gestor.buscarPorDni(dni);
        if(asistente != null){
            System.out.println(asistente);
        }
        else{
            System.out.println("No se ha encontrado ningún asistente con ese DNI");
        }
    }
    public static void eliminarAsistentePorDni(Gestor_Congreso gestor, Scanner in){
        System.out.print("Introduce el DNI para eliminar: ");
        String dni = in.nextLine().trim();
        Asistentes asistente = gestor.buscarPorDni(dni);
        if(asistente!= null){
            gestor.eliminarPorDni(dni);
            System.out.println("Asistente eliminado correctamente");
        }
        else{
            System.out.println("No se ha encontrado ningún asistente con ese DNI");
        }
    }
    public static void mostrarAsistentesAnteriores(Gestor_Congreso gestor, Scanner in){
        System.out.print("Introduce la fecha y hora (dd/MM/yyyy:HH:mm:ss) -> ");
        String fecha=in.nextLine().trim();
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy:HH:mm:ss");
        if(fecha.matches("dd/MM/yyyy:HH:mm:ss")){
            int dia = Integer.parseInt(fecha.substring(0,2));
            int mes = Integer.parseInt(fecha.substring(3,5));
            int anio = Integer.parseInt(fecha.substring(6,10));
            int hora = Integer.parseInt(fecha.substring(11,13));
            int minuto = Integer.parseInt(fecha.substring(14, 16));
            int segundo = Integer.parseInt(fecha.substring(17));

            LocalDateTime limite = LocalDateTime.of(anio, mes, dia, hora, minuto, segundo);
            gestor.mostrarAsistentesAntes(limite);
        }
        else{
            System.out.println("El formato de la fecha es incorrecto");
        }
    }

    public static void main(String[] args)throws EmailInvalidoException{
        Scanner in = new Scanner(System.in);
        Gestor_Congreso gestor = new Gestor_Congreso();
        int opc=0;
        do{
            mostrarMenu();
            try{
                opc=Integer.parseInt(in.nextLine().trim());
                switch(opc){
                    case 1->registrarAsistente(gestor, in);
                    case 2->gestor.mostrarAsistente();
                    case 3 -> System.out.println(gestor.mostrarEstadisticas());
                    case 4 -> buscarAsistentePorDni(gestor, in);
                    case 5 -> eliminarAsistentePorDni(gestor, in);
                    case 6 -> mostrarAsistentesAnteriores(gestor, in);
                    case 7 -> gestor.mostrarOrdenadoApellido();
                    case 8 -> gestor.mostrarOrdenadoNombre();
                    case 9 -> gestor.mostrarOrdenadoFecha();
                    case 10-> System.out.println("Has salido del programa correctamente");
                    default-> System.out.println("Opción no válida. Selecciona una opción del 1-10");
                }
            }
            catch (NumberFormatException nfe){
                System.out.println("Debes escribir un numero del 1-10");
            }
        }
        while(opc!=10);
    }
}
