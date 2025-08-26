import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;

public class BusquedaBestFirst {
    public static void resolver() {
        Estado inicial = new Estado(0, 0, null);
        PriorityQueue<Estado> frontera = new PriorityQueue<>(Comparator.comparingInt(Estado::heuristica));
        Set<Estado> visitados = new HashSet<>();

        frontera.add(inicial);

        while (!frontera.isEmpty()) {
            Estado actual = frontera.poll();

            // Verificar estado meta (j5 == 2)
            if (actual.j5 == 2) {
                imprimirSolucion(actual);
                return;
            }

            visitados.add(actual);

            for (Estado sucesor : ProblemaJarras.sucesores(actual)) {
                if (!visitados.contains(sucesor)) {
                    frontera.add(sucesor);
                }
            }
        }
        System.out.println("No se encontró solución.");
    }

    // Reconstruir e imprimir el camino
    private static void imprimirSolucion(Estado meta) {
        List<Estado> camino = new ArrayList<>();
        Estado actual = meta;
        while (actual != null) {
            camino.add(actual);
            actual = actual.padre;
        }
        Collections.reverse(camino);

        System.out.println("Camino solución:");
        for (Estado e : camino) {
            System.out.println(e);
        }
    }
}
