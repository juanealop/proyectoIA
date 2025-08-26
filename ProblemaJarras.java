import java.util.ArrayList;
import java.util.List;

public class ProblemaJarras {
     public static final int CAP_J4 = 4;
    public static final int CAP_J5 = 5;

    // Generar sucesores a partir de un estado
    public static List<Estado> sucesores(Estado e) {
        List<Estado> lista = new ArrayList<>();
        int j4 = e.j4;
        int j5 = e.j5;

        // Llenar jarras
        lista.add(new Estado(CAP_J4, j5, e)); // llenar j4
        lista.add(new Estado(j4, CAP_J5, e)); // llenar j5

        // Vaciar jarras
        lista.add(new Estado(0, j5, e)); // vaciar j4
        lista.add(new Estado(j4, 0, e)); // vaciar j5

        // Verter de j4 a j5
        int transfer1 = Math.min(j4, CAP_J5 - j5);
        lista.add(new Estado(j4 - transfer1, j5 + transfer1, e));

        // Verter de j5 a j4
        int transfer2 = Math.min(j5, CAP_J4 - j4);
        lista.add(new Estado(j4 + transfer2, j5 - transfer2, e));

        return lista;
    }
}
