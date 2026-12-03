package grafos.busca;

import grafos.Grafo;
import java.util.Arrays;

public class BuscaBFSMain {
    public static void main(String[] args) {
        Grafo g = new Grafo(7, false);
        g.adicionarAresta(0, 1);
        g.adicionarAresta(0, 2);
        g.adicionarAresta(1, 3);
        g.adicionarAresta(2, 4);
        g.adicionarAresta(4, 5);
        // vértice 6 fica isolado
        System.out.println("Distâncias a partir de 0: " + Arrays.toString(BuscaBFS.bfs(g, 0)));
    }
}
