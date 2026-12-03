package grafos.topologica;

import grafos.Grafo;
import grafos.Grafo.Aresta;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/** Ordenação topológica por DFS: ordem inversa do fim da visita. Detecta ciclos (aresta para cinza). O(V + E). */
public class TopologicaDFS {

    private static final int BRANCO = 0, CINZA = 1, PRETO = 2;

    public static List<Integer> dfs(Grafo g) {
        int n = g.getN();
        int[] cor = new int[n];
        Deque<Integer> pilha = new ArrayDeque<>(); // ao terminar um vértice, ele é empilhado
        for (int u = 0; u < n; u++) {
            if (cor[u] == BRANCO) visitar(g, u, cor, pilha);
        }
        return new ArrayList<>(pilha); // iteração do topo para a base dá a ordem topológica
    }

    private static void visitar(Grafo g, int u, int[] cor, Deque<Integer> pilha) {
        cor[u] = CINZA;
        for (Aresta a : g.vizinhos(u)) {
            if (cor[a.destino] == CINZA) throw new IllegalStateException("O grafo possui ciclo");
            if (cor[a.destino] == BRANCO) visitar(g, a.destino, cor, pilha);
        }
        cor[u] = PRETO;
        pilha.push(u);
    }
}
