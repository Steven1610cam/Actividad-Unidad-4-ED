package arboles;

import java.util.PriorityQueue;

/**
 *
 * @author STEVEN AF
 */
public class Emergencia {

    public static void ejecutar() {

        PriorityQueue<Paciente> cola = new PriorityQueue<>();

        cola.add(new Paciente("Carlos", 2));
        cola.add(new Paciente("Ana", 5));
        cola.add(new Paciente("Laura", 3));
        cola.add(new Paciente("Pedro", 4));

        System.out.println("\n--- Simulador de Emergencias (Heap) ---");
        System.out.println("Orden de atención:");

        while (!cola.isEmpty()) {
            System.out.println(cola.poll());
        }
    }
}

