package grafos.caminho;

import grafos.Grafo;
import grafos.Grafo.Aresta;
import java.util.Arrays;

/** Bellman-Ford. Aceita pesos negativos e detecta ciclos negativos. O(V * E). */
public class CaminhoBellmanFord {

    public static final long INF = Long.MAX_VALUE / 2;

    public static long[] bellmanFord(Grafo g, int origem) {
        int n = g.getN();
        long[] dist = new long[n];
        Arrays.fill(dist, INF);
        dist[origem] = 0;

        for (int i = 0; i < n - 1; i++) {
            boolean mudou = false;
            for (int u = 0; u < n; u++) {
                if (dist[u] == INF) continue;
                for (Aresta a : g.vizinhos(u)) {
                    if (dist[u] + a.peso < dist[a.destino]) {
                        dist[a.destino] = dist[u] + a.peso;
                        mudou = true;
                    }
                }
            }
            if (!mudou) break;
        }

        for (int u = 0; u < n; u++) {
            if (dist[u] == INF) continue;
            for (Aresta a : g.vizinhos(u)) {
                if (dist[u] + a.peso < dist[a.destino]) {
                    throw new IllegalStateException("Ciclo negativo detectado");
                }
            }
        }
        return dist;
    }
}
