package congreso;

import java.time.*;
import java.time.format.DateTimeFormatter;

public class Asistentes implements Comparable<Asistentes>{
    protected String dni;
    protected String nombre;
    protected String apellidos;
    protected String email;
    protected LocalDateTime fecha_hora;

    public Asistentes(String dni, String nombre, String apellidos, String email, LocalDateTime fecha_hora) throws EmailInvalidoException{
        this(dni, nombre, apellidos, email);
        this.fecha_hora=fecha_hora;
    }
    public Asistentes(String dni, String nombre, String apellidos, String email) throws EmailInvalidoException{
        this.dni=dni;
        this.nombre=nombre;
        this.apellidos=apellidos;
        if(email.matches(".*[A-Za-z]@[A-Za-z].*")) {
            this.email = email;
        }else{
            throw new EmailInvalidoException("El email no es válido");
        }
        this.fecha_hora=LocalDateTime.now();
    }
    @Override
    public String toString(){
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy:HH:mm:ss");
        return "DNI: " + this.dni + " Nombre: " + this.nombre +
                " Apellidos: " + this.apellidos +
                " Fecha y hora registrados: " + this.fecha_hora.format(f);
    }
    @Override
    public int compareTo(Asistentes c){
        int fecha = this.fecha_hora.compareTo(c.fecha_hora);
        if (this.dni.equalsIgnoreCase((c.dni))) {
            return 0;
        }
        else if(fecha != 0){
            return fecha;
        }
        else{
            return this.dni.compareToIgnoreCase(c.dni);
        }

    }
    @Override
    public boolean equals(Object obj){
        if(obj instanceof Asistentes c){
            return c.dni.equalsIgnoreCase(this.dni);
        }
        else{
            return false;
        }
    }
    @Override
    public int hashCode(){
        return this.dni.hashCode();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDateTime getFecha_hora() {
        return fecha_hora;
    }

    public void setFecha_hora(LocalDateTime fecha_hora) {
        this.fecha_hora = fecha_hora;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

}