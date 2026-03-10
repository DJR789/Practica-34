package congreso;

import java.time.LocalDateTime;

public class Profesionales extends Asistentes {
    protected String empresa;
    protected String cargo;
    public Profesionales(String dni, String nombre, String apellidos, String email, LocalDateTime fecha_hora, String empresa, String cargo) throws EmailInvalidoException {
        super(dni, nombre, apellidos, email, fecha_hora);
        this.empresa=empresa;
        this.cargo=cargo;
    }
    public Profesionales(String dni, String nombre, String apellidos, String email, String empresa, String cargo) throws EmailInvalidoException {
        this(dni, nombre, apellidos, email, LocalDateTime.now(), empresa, cargo);
    }

    @Override
    public String toString(){
        return super.toString() + " Empresa: " + this.empresa + " Cargo: " + this.cargo;
    }
    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
}