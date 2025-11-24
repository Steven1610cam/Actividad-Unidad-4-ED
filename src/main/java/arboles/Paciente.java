package arboles;

/**
 *
 * @author STEVEN AF
 */
public class Paciente implements Comparable<Paciente> {

    String nombre;
    int prioridad;

    public Paciente(String nombre, int prioridad) {
        this.nombre = nombre;
        this.prioridad = prioridad;
    }

    @Override
    public int compareTo(Paciente o) {
        return Integer.compare(o.prioridad, this.prioridad);
    }

    @Override
    public String toString() {
        return nombre + " - Prioridad " + prioridad;
    }
}

