package grafos.topologica;

import grafos.Grafo;
import grafos.Grafo.Aresta;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

/** Kahn com fila de prioridade: produz a ordem topológica lexicograficamente menor. O((V + E) log V). */
public class TopologicaKahnLexicografica {

    public static List<Integer> kahn(Grafo g) {
        int n = g.getN();
        int[] grau = new int[n];
        for (int u = 0; u < n; u++) {
            for (Aresta a : g.vizinhos(u)) grau[a.destino]++;
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int u = 0; u < n; u++) {
            if (grau[u] == 0) pq.offer(u);
        }
        List<Integer> ordem = new ArrayList<>();
        while (!pq.isEmpty()) {
            int u = pq.poll();
            ordem.add(u);
            for (Aresta a : g.vizinhos(u)) {
                if (--grau[a.destino] == 0) pq.offer(a.destino);
            }
        }
        if (ordem.size() != n) throw new IllegalStateException("O grafo possui ciclo");
        return ordem;
    }
}
