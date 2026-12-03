package grafos.caminho;

import grafos.Grafo;
import java.util.Arrays;

public class CaminhoDijkstraMain {
    public static void main(String[] args) {
        Grafo g = new Grafo(5, true);
        g.adicionarAresta(0, 1, 4);
        g.adicionarAresta(0, 2, 1);
        g.adicionarAresta(2, 1, 2);
        g.adicionarAresta(1, 3, 1);
        g.adicionarAresta(2, 3, 5);
        g.adicionarAresta(3, 4, 3);
        System.out.println("Dijkstra a partir de 0: " + Arrays.toString(CaminhoDijkstra.dijkstra(g, 0)));
    }
}
