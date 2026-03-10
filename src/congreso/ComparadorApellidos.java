package congreso;

import java.util.Comparator;

public class ComparadorApellidos implements Comparator<Asistentes>{
    @Override
    public int compare(Asistentes c1, Asistentes c2){
        int comparacion = c1.getApellidos().compareToIgnoreCase(c2.getApellidos());
        if(comparacion==0){
            return c1.getDni().compareToIgnoreCase(c2.getDni());
        }
        else{
            return comparacion;
        }
    }
}