import java.util.Objects;

public class Estado {  
    int j4; // litros en jarra de 4
    int j5; // litros en jarra de 5
    Estado padre;

    public Estado(int j4, int j5, Estado padre) {
        this.j4 = j4;
        this.j5 = j5;
        this.padre = padre;
    }

    // Heurística: distancia de j5 al valor objetivo (2)
    public int heuristica() {
        return Math.abs(j5 - 2);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Estado)) return false;
        Estado e = (Estado) obj;
        return this.j4 == e.j4 && this.j5 == e.j5;
    }

    @Override
    public int hashCode() {
        return Objects.hash(j4, j5);
    }

    @Override
    public String toString() {
        return "(" + j4 + ", " + j5 + ")";
    }

    
}
