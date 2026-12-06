import java.util.*;

class Dijkstra {
    private int V; // número de vértices
    private List<List<Edge>> adj; // lista de adjacência

    public Dijkstra(int vertices) {
        this.V = vertices;
        adj = new ArrayList<>();
        for (int i = 0; i < vertices; i++) {
            adj.add(new ArrayList<>());
        }
    }

    public void adicionarAresta(int origem, int destino, double peso) {
        adj.get(origem).add(new Edge(origem, destino, peso));
    }

    public void calcularMenorCaminho(int fonte) {
        double[] dist = new double[V];
        Arrays.fill(dist, Double.POSITIVE_INFINITY);
        dist[fonte] = 0;

        PriorityQueue<int[]> fila = new PriorityQueue<>(Comparator.comparingDouble(a -> a[1]));
        fila.offer(new int[]{fonte, 0});

        while (!fila.isEmpty()) {
            int[] atual = fila.poll();
            int u = atual[0];
            double distanciaAtual = atual[1];

            if (distanciaAtual > dist[u]) continue; // já temos melhor caminho

            for (Edge e : adj.get(u)) {
                if (dist[u] + e.peso < dist[e.destino]) {
                    dist[e.destino] = dist[u] + e.peso;
                    fila.offer(new int[]{e.destino, (int) dist[e.destino]});
                }
            }
        }

        // Exibe resultados
        System.out.println("Distâncias a partir do vértice " + fonte + ":");
        for (int i = 0; i < V; i++) {
            System.out.println("Para " + i + " -> " + dist[i]);
        }
    }

    public void mostrar(){
        System.out.println("digraph G {");
        for(List<Edge> l: adj){
            for(Edge e: l){
                System.out.println(""+ e.origem + "->" + e.destino + "[label=\"" + e.peso + "\"]");
            }
        }
        System.out.println("}");
    }

    // Exemplo de uso
    public static void main(String[] args) {
        Dijkstra grafo = new Dijkstra(6);
        grafo.adicionarAresta(0, 1, 7);
        grafo.adicionarAresta(0, 2, 9);
        grafo.adicionarAresta(0, 5, 14);
        grafo.adicionarAresta(1, 2, 10);
        grafo.adicionarAresta(1, 3, 15);
        grafo.adicionarAresta(2, 3, 11);
        grafo.adicionarAresta(2, 5, 2);
        grafo.adicionarAresta(3, 4, 6);
        grafo.adicionarAresta(5, 4, 9);

        grafo.mostrar();

        grafo.calcularMenorCaminho(0);
    }
}