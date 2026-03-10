package congreso;


import java.time.LocalDateTime;

public class Ponentes extends Asistentes {
    protected String especialidad;

    public Ponentes(String dni, String nombre, String apellidos, String email, LocalDateTime fecha_hora, String especialidad) throws EmailInvalidoException {
        super(dni, nombre, apellidos, email, fecha_hora);
        this.especialidad=especialidad;
    }
    public Ponentes(String dni, String nombre, String apellidos, String email, String especialidad) throws EmailInvalidoException {
        this(dni, nombre, apellidos, email, LocalDateTime.now(), especialidad);
    }
    @Override
    public String toString(){
        return super.toString() + " Especialidad: " + this.especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

}
