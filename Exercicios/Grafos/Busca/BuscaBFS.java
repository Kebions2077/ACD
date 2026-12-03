package grafos.busca;

import grafos.Grafo;
import grafos.Grafo.Aresta;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

/** Busca em largura (BFS). Retorna a distância em número de arestas a partir da origem (-1 = inalcançável). O(V + E). */
public class BuscaBFS {

    public static int[] bfs(Grafo g, int origem) {
        int[] dist = new int[g.getN()];
        Arrays.fill(dist, -1);
        dist[origem] = 0;
        Queue<Integer> fila = new ArrayDeque<>();
        fila.offer(origem);
        while (!fila.isEmpty()) {
            int u = fila.poll();
            for (Aresta a : g.vizinhos(u)) {
                if (dist[a.destino] == -1) {
                    dist[a.destino] = dist[u] + 1;
                    fila.offer(a.destino);
                }
            }
        }
        return dist;
    }
}
