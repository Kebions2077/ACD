package grafos.busca;

import grafos.Grafo;
import grafos.Grafo.Aresta;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/** Busca em profundidade iterativa, usando uma pilha explícita. Evita estouro de pilha da recursão. */
public class BuscaDFSIterativo {

    public static List<Integer> dfs(Grafo g, int origem) {
        boolean[] visitado = new boolean[g.getN()];
        List<Integer> ordem = new ArrayList<>();
        Deque<Integer> pilha = new ArrayDeque<>();
        pilha.push(origem);
        while (!pilha.isEmpty()) {
            int u = pilha.pop();
            if (visitado[u]) continue;
            visitado[u] = true;
            ordem.add(u);
            // Empilha na ordem inversa para visitar os vizinhos na mesma ordem da versão recursiva.
            List<Aresta> viz = g.vizinhos(u);
            for (int i = viz.size() - 1; i >= 0; i--) {
                int v = viz.get(i).destino;
                if (!visitado[v]) pilha.push(v);
            }
        }
        return ordem;
    }
}
