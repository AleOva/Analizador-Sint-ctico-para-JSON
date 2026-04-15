import java.io.*;

public class Main {
    public static void main(String[] args) {
        try {
            Lexer lexer = new Lexer(new FileReader("entrada.json"));
            parser p = new parser(lexer);
            p.parse();

            // Guardar el código para Graphviz
            String grafo = "digraph G {\n" + p.root.getDot() + "}";
            BufferedWriter writer = new BufferedWriter(new FileWriter("arbol.dot"));
            writer.write(grafo);
            writer.close();

            System.out.println("¡Éxito! Archivo arbol.dot generado.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}