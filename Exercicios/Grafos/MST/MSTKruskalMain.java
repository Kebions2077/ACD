package grafos.mst;

import grafos.Grafo;
import grafos.Grafo.Aresta;
import java.util.List;

public class MSTKruskalMain {
    public static void main(String[] args) {
        Grafo g = new Grafo(5, false);
        g.adicionarAresta(0, 1, 4);
        g.adicionarAresta(0, 2, 3);
        g.adicionarAresta(1, 2, 1);
        g.adicionarAresta(1, 3, 2);
        g.adicionarAresta(2, 3, 4);
        g.adicionarAresta(3, 4, 2);
        List<Aresta> mst = MSTKruskal.kruskal(g);
        int total = 0;
        for (Aresta a : mst) {
            System.out.println(a.origem + " - " + a.destino + " (peso " + a.peso + ")");
            total += a.peso;
        }
        System.out.println("Peso total: " + total);
    }
}
