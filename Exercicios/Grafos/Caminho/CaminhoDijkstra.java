package grafos.caminho;

import grafos.Grafo;
import grafos.Grafo.Aresta;
import java.util.Arrays;
import java.util.PriorityQueue;

/** Dijkstra com fila de prioridade. Exige pesos não negativos. O((V + E) log V). */
public class CaminhoDijkstra {

    public static final long INF = Long.MAX_VALUE / 2;

    public static long[] dijkstra(Grafo g, int origem) {
        long[] dist = new long[g.getN()];
        Arrays.fill(dist, INF);
        dist[origem] = 0;
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        pq.offer(new long[]{0, origem});
        while (!pq.isEmpty()) {
            long[] atual = pq.poll();
            int u = (int) atual[1];
            if (atual[0] > dist[u]) continue; // entrada obsoleta
            for (Aresta a : g.vizinhos(u)) {
                long nova = dist[u] + a.peso;
                if (nova < dist[a.destino]) {
                    dist[a.destino] = nova;
                    pq.offer(new long[]{nova, a.destino});
                }
            }
        }
        return dist;
    }
}
