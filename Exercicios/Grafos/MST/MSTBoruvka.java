package grafos.mst;

import grafos.Grafo;
import grafos.Grafo.Aresta;
import grafos.UnionFind;
import java.util.ArrayList;
import java.util.List;

/** Borůvka: em cada rodada, cada componente escolhe sua aresta mínima de saída. O(E log V). */
public class MSTBoruvka {

    public static List<Aresta> boruvka(Grafo g) {
        int n = g.getN();
        UnionFind uf = new UnionFind(n);
        List<Aresta> mst = new ArrayList<>();
        int componentes = n;

        while (componentes > 1) {
            Aresta[] melhor = new Aresta[n]; // indexado pela raiz da componente
            for (Aresta a : g.getArestas()) {
                int ca = uf.find(a.origem), cb = uf.find(a.destino);
                if (ca == cb) continue;
                if (melhor[ca] == null || a.peso < melhor[ca].peso) melhor[ca] = a;
                if (melhor[cb] == null || a.peso < melhor[cb].peso) melhor[cb] = a;
            }
            boolean adicionou = false;
            for (int c = 0; c < n; c++) {
                Aresta a = melhor[c];
                if (a != null && uf.unir(a.origem, a.destino)) {
                    mst.add(a);
                    componentes--;
                    adicionou = true;
                }
            }
            if (!adicionou) break; // grafo desconexo
        }
        return mst;
    }
}
