package grafos.topologica;

import grafos.Grafo;
import grafos.Grafo.Aresta;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/** Ordenação topológica por Kahn (grau de entrada). Lança exceção se houver ciclo. O(V + E). */
public class TopologicaKahn {

    public static List<Integer> kahn(Grafo g) {
        int n = g.getN();
        int[] grau = new int[n];
        for (int u = 0; u < n; u++) {
            for (Aresta a : g.vizinhos(u)) grau[a.destino]++;
        }
        Deque<Integer> fila = new ArrayDeque<>();
        for (int u = 0; u < n; u++) {
            if (grau[u] == 0) fila.offer(u);
        }
        List<Integer> ordem = new ArrayList<>();
        while (!fila.isEmpty()) {
            int u = fila.poll();
            ordem.add(u);
            for (Aresta a : g.vizinhos(u)) {
                if (--grau[a.destino] == 0) fila.offer(a.destino);
            }
        }
        if (ordem.size() != n) throw new IllegalStateException("O grafo possui ciclo");
        return ordem;
    }
}
