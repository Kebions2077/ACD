package grafos.busca;

import grafos.Grafo;
import grafos.Grafo.Aresta;
import java.util.ArrayList;
import java.util.List;

/** Busca em profundidade recursiva. Retorna a ordem de visita dos vértices alcançáveis. O(V + E). */
public class BuscaDFSRecursivo {

    public static List<Integer> dfs(Grafo g, int origem) {
        boolean[] visitado = new boolean[g.getN()];
        List<Integer> ordem = new ArrayList<>();
        visitar(g, origem, visitado, ordem);
        return ordem;
    }

    private static void visitar(Grafo g, int u, boolean[] visitado, List<Integer> ordem) {
        visitado[u] = true;
        ordem.add(u);
        for (Aresta a : g.vizinhos(u)) {
            if (!visitado[a.destino]) {
                visitar(g, a.destino, visitado, ordem);
            }
        }
    }
}
