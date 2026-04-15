import java.util.ArrayList;
import java.util.List;

public class Nodo {
    public String nombre;
    public String valor;
    public List<Nodo> hijos = new ArrayList<>();
    public int id;
    private static int contador = 0;

    public Nodo(String nombre) {
        this.nombre = nombre;
        this.id = contador++;
    }

    public Nodo(String nombre, String valor) {
        this(nombre);
        this.valor = valor;
    }

    public void addChild(Nodo hijo) {
        hijos.add(hijo);
    }

    public String getDot() {
        StringBuilder dot = new StringBuilder();
        String label = (valor != null) ? nombre + " (" + valor.replace("\"", "") + ")" : nombre;
        dot.append("n").append(id).append(" [label=\"").append(label).append("\"];\n");
        for (Nodo hijo : hijos) {
            dot.append("n").append(id).append(" -> n").append(hijo.id).append(";\n");
            dot.append(hijo.getDot());
        }
        return dot.toString();
    }
}