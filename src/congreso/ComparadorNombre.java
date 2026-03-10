package congreso;

import java.util.Comparator;

public class ComparadorNombre implements Comparator<Asistentes> {
    @Override
    public int compare(Asistentes c1, Asistentes c2){
        int comparacion = c1.getNombre().compareToIgnoreCase(c2.getNombre());
        if(comparacion==0){
            return c1.getDni().compareToIgnoreCase(c2.getDni());
        }
        else{
            return comparacion;
        }
    }
}