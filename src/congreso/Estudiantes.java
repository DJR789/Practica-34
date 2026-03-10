package congreso;

import java.time.LocalDateTime;

public class Estudiantes extends Asistentes {
    protected String centro;
    public Estudiantes(String dni, String nombre, String apellidos, String email, LocalDateTime fecha_hora, String centro) throws EmailInvalidoException {
        super(dni, nombre, apellidos, email, fecha_hora);
        this.centro=centro;
    }
    public Estudiantes(String dni, String nombre, String apellidos, String email, String centro) throws EmailInvalidoException {
        this(dni, nombre, apellidos, email, LocalDateTime.now(), centro);
    }
    @Override
    public String toString(){
        return super.toString() + " Centro: " + this.centro;
    }
    public String getCentro() {
        return centro;
    }

    public void setCentro(String centro) {
        this.centro = centro;
    }
}