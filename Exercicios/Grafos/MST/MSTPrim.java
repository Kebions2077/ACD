package grafos.mst;

import grafos.Grafo;
import grafos.Grafo.Aresta;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/** Prim com fila de prioridade: cresce a árvore a partir do vértice 0. Assume grafo conexo. O(E log V). */
public class MSTPrim {

    public static List<Aresta> prim(Grafo g) {
        int n = g.getN();
        List<Aresta> mst = new ArrayList<>();
        if (n == 0) return mst;
        boolean[] noMST = new boolean[n];
        PriorityQueue<Aresta> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a.peso));
        noMST[0] = true;
        pq.addAll(g.vizinhos(0));
        while (!pq.isEmpty()) {
            Aresta a = pq.poll();
            if (noMST[a.destino]) continue;
            noMST[a.destino] = true;
            mst.add(a);
            for (Aresta b : g.vizinhos(a.destino)) {
                if (!noMST[b.destino]) pq.offer(b);
            }
        }
        return mst;
    }
}
