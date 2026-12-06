import java.util.*;

/**
 * Fundamentos de grafos em Java: lista de adjacência, BFS, DFS,
 * componentes conexas, detecção de ciclo, ordenação topológica e Dijkstra.
 */
public class Grafo {

    static class Aresta {
        final int destino;
        final int peso;

        Aresta(int destino, int peso) {
            this.destino = destino;
            this.peso = peso;
        }
    }

    private final int n;                 // número de vértices (0..n-1)
    private final boolean direcionado;
    private final List<List<Aresta>> adj;

    public Grafo(int n, boolean direcionado) {
        this.n = n;
        this.direcionado = direcionado;
        this.adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
    }

    public void adicionarAresta(int u, int v) {
        adicionarAresta(u, v, 1);
    }

    public void adicionarAresta(int u, int v, int peso) {
        adj.get(u).add(new Aresta(v, peso));
        if (!direcionado) adj.get(v).add(new Aresta(u, peso));
    }

    // ---------- BFS: visita por níveis (menor caminho em nº de arestas) ----------
    public List<Integer> bfs(int origem) {
        List<Integer> ordem = new ArrayList<>();
        boolean[] visitado = new boolean[n];
        Queue<Integer> fila = new ArrayDeque<>();

        visitado[origem] = true;
        fila.add(origem);
        while (!fila.isEmpty()) {
            int u = fila.poll();
            ordem.add(u);
            for (Aresta a : adj.get(u)) {
                if (!visitado[a.destino]) {
                    visitado[a.destino] = true;
                    fila.add(a.destino);
                }
            }
        }
        return ordem;
    }

    // Distância em número de arestas a partir da origem (-1 = inalcançável)
    public int[] distanciasBfs(int origem) {
        int[] dist = new int[n];
        Arrays.fill(dist, -1);
        Queue<Integer> fila = new ArrayDeque<>();
        dist[origem] = 0;
        fila.add(origem);
        while (!fila.isEmpty()) {
            int u = fila.poll();
            for (Aresta a : adj.get(u)) {
                if (dist[a.destino] == -1) {
                    dist[a.destino] = dist[u] + 1;
                    fila.add(a.destino);
                }
            }
        }
        return dist;
    }

    // ---------- DFS: mergulha o máximo possível antes de voltar ----------
    public List<Integer> dfs(int origem) {
        List<Integer> ordem = new ArrayList<>();
        dfs(origem, new boolean[n], ordem);
        return ordem;
    }

    private void dfs(int u, boolean[] visitado, List<Integer> ordem) {
        visitado[u] = true;
        ordem.add(u);
        for (Aresta a : adj.get(u)) {
            if (!visitado[a.destino]) dfs(a.destino, visitado, ordem);
        }
    }

    // ---------- Componentes conexas (grafo não direcionado) ----------
    public List<List<Integer>> componentesConexas() {
        List<List<Integer>> componentes = new ArrayList<>();
        boolean[] visitado = new boolean[n];
        for (int v = 0; v < n; v++) {
            if (!visitado[v]) {
                List<Integer> comp = new ArrayList<>();
                dfs(v, visitado, comp);
                componentes.add(comp);
            }
        }
        return componentes;
    }

    // ---------- Detecção de ciclo ----------
    public boolean temCiclo() {
        if (direcionado) {
            int[] cor = new int[n]; // 0 = branco, 1 = cinza (na pilha), 2 = preto
            for (int v = 0; v < n; v++) {
                if (cor[v] == 0 && cicloDirecionado(v, cor)) return true;
            }
            return false;
        }
        boolean[] visitado = new boolean[n];
        for (int v = 0; v < n; v++) {
            if (!visitado[v] && cicloNaoDirecionado(v, -1, visitado)) return true;
        }
        return false;
    }

    private boolean cicloDirecionado(int u, int[] cor) {
        cor[u] = 1;
        for (Aresta a : adj.get(u)) {
            if (cor[a.destino] == 1) return true;           // aresta de retorno
            if (cor[a.destino] == 0 && cicloDirecionado(a.destino, cor)) return true;
        }
        cor[u] = 2;
        return false;
    }

    private boolean cicloNaoDirecionado(int u, int pai, boolean[] visitado) {
        visitado[u] = true;
        for (Aresta a : adj.get(u)) {
            if (!visitado[a.destino]) {
                if (cicloNaoDirecionado(a.destino, u, visitado)) return true;
            } else if (a.destino != pai) {
                return true;
            }
        }
        return false;
    }

    // ---------- Ordenação topológica (Kahn) - só para DAGs ----------
    public List<Integer> ordenacaoTopologica() {
        if (!direcionado) throw new IllegalStateException("Requer grafo direcionado");
        int[] grauEntrada = new int[n];
        for (int u = 0; u < n; u++)
            for (Aresta a : adj.get(u)) grauEntrada[a.destino]++;

        Queue<Integer> fila = new ArrayDeque<>();
        for (int v = 0; v < n; v++) if (grauEntrada[v] == 0) fila.add(v);

        List<Integer> ordem = new ArrayList<>();
        while (!fila.isEmpty()) {
            int u = fila.poll();
            ordem.add(u);
            for (Aresta a : adj.get(u)) {
                if (--grauEntrada[a.destino] == 0) fila.add(a.destino);
            }
        }
        if (ordem.size() != n) throw new IllegalStateException("O grafo tem ciclo");
        return ordem;
    }

    // ---------- Dijkstra: menor caminho com pesos não negativos ----------
    public int[] dijkstra(int origem) {
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[origem] = 0;

        // par {vértice, distância}
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(p -> p[1]));
        pq.add(new int[]{origem, 0});

        while (!pq.isEmpty()) {
            int[] atual = pq.poll();
            int u = atual[0];
            if (atual[1] > dist[u]) continue; // entrada desatualizada
            for (Aresta a : adj.get(u)) {
                int nova = dist[u] + a.peso;
                if (nova < dist[a.destino]) {
                    dist[a.destino] = nova;
                    pq.add(new int[]{a.destino, nova});
                }
            }
        }
        return dist;
    }

    // ---------- Demonstração ----------
    public static void main(String[] args) {
        // Grafo não direcionado e ponderado
        Grafo g = new Grafo(7, false);
        g.adicionarAresta(0, 1, 4);
        g.adicionarAresta(0, 2, 1);
        g.adicionarAresta(2, 1, 2);
        g.adicionarAresta(1, 3, 5);
        g.adicionarAresta(2, 3, 8);
        g.adicionarAresta(4, 5, 3); // outra componente; vértice 6 isolado

        System.out.println("BFS a partir de 0: " + g.bfs(0));
        System.out.println("DFS a partir de 0: " + g.dfs(0));
        System.out.println("Distâncias BFS:    " + Arrays.toString(g.distanciasBfs(0)));
        System.out.println("Componentes:       " + g.componentesConexas());
        System.out.println("Tem ciclo?         " + g.temCiclo());
        System.out.println("Dijkstra de 0:     " + Arrays.toString(g.dijkstra(0)));

        // Grafo direcionado acíclico (DAG)
        Grafo dag = new Grafo(6, true);
        dag.adicionarAresta(5, 2);
        dag.adicionarAresta(5, 0);
        dag.adicionarAresta(4, 0);
        dag.adicionarAresta(4, 1);
        dag.adicionarAresta(2, 3);
        dag.adicionarAresta(3, 1);

        System.out.println("DAG tem ciclo?     " + dag.temCiclo());
        System.out.println("Ordem topológica:  " + dag.ordenacaoTopologica());
    }
}
