package grafos.caminho;

import grafos.Grafo;
import grafos.Grafo.Aresta;
import java.util.Arrays;

/** Floyd-Warshall: caminho mínimo entre todos os pares. Aceita pesos negativos. O(V³). */
public class CaminhoFloydWarshall {

    public static final long INF = Long.MAX_VALUE / 4;

    public static long[][] floydWarshall(Grafo g) {
        int n = g.getN();
        long[][] d = new long[n][n];
        for (long[] linha : d) Arrays.fill(linha, INF);
        for (int i = 0; i < n; i++) d[i][i] = 0;
        for (int u = 0; u < n; u++) {
            for (Aresta a : g.vizinhos(u)) {
                d[u][a.destino] = Math.min(d[u][a.destino], a.peso);
            }
        }

        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                if (d[i][k] == INF) continue;
                for (int j = 0; j < n; j++) {
                    if (d[k][j] != INF && d[i][k] + d[k][j] < d[i][j]) {
                        d[i][j] = d[i][k] + d[k][j];
                    }
                }
            }
        }

        for (int i = 0; i < n; i++) {
            if (d[i][i] < 0) throw new IllegalStateException("Ciclo negativo detectado");
        }
        return d;
    }
}
