package grafos.caminho;

import grafos.Grafo;
import java.util.Arrays;

public class CaminhoBellmanFordMain {
    public static void main(String[] args) {
        Grafo g = new Grafo(5, true);
        g.adicionarAresta(0, 1, 6);
        g.adicionarAresta(0, 2, 7);
        g.adicionarAresta(1, 2, 8);
        g.adicionarAresta(1, 3, -4);   // peso negativo
        g.adicionarAresta(2, 3, 9);
        g.adicionarAresta(3, 1, 2);
        g.adicionarAresta(3, 4, 3);
        System.out.println("Bellman-Ford a partir de 0: " + Arrays.toString(CaminhoBellmanFord.bellmanFord(g, 0)));
    }
}
