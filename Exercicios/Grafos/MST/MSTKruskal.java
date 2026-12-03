package grafos.mst;

import grafos.Grafo;
import grafos.Grafo.Aresta;
import grafos.UnionFind;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Kruskal: ordena as arestas e adiciona as que não formam ciclo (Union-Find). O(E log E). Grafo não direcionado. */
public class MSTKruskal {

    public static List<Aresta> kruskal(Grafo g) {
        List<Aresta> ordenadas = new ArrayList<>(g.getArestas());
        ordenadas.sort(Comparator.comparingInt(a -> a.peso));
        UnionFind uf = new UnionFind(g.getN());
        List<Aresta> mst = new ArrayList<>();
        for (Aresta a : ordenadas) {
            if (uf.unir(a.origem, a.destino)) {
                mst.add(a);
            }
        }
        return mst;
    }
}
