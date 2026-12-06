import java.util.*;

public class BellmanFord {
    private int V; // número de vértices
    private List<Edge> arestas;

    public BellmanFord(int vertices) {
        this.V = vertices;
        this.arestas = new ArrayList<>();
    }

    public void adicionarAresta(int origem, int destino, double peso) {
        arestas.add(new Edge(origem, destino, peso));
    }

    public void calcularMenorCaminho(int fonte) {
        double[] dist = new double[V];
        Arrays.fill(dist, Double.POSITIVE_INFINITY);
        dist[fonte] = 0;

        // Relaxamento (V - 1) vezes
        for (int i = 1; i < V; i++) {
            for (Edge e : arestas) {
                if (dist[e.origem] + e.peso < dist[e.destino]) {
                    dist[e.destino] = dist[e.origem] + e.peso;
                }
            }
        }

        // Detecção de ciclo negativo
        for (Edge e : arestas) {
            if (dist[e.origem] + e.peso < dist[e.destino]) {
                System.out.println("Grafo contém ciclo de peso negativo!");
                return;
            }
        }

        // Exibe distâncias
        System.out.println("Distâncias a partir do vértice " + fonte + ":");
        for (int i = 0; i < V; i++) {
            System.out.println("Para " + i + " -> " + dist[i]);
        }
    }
    public void mostrar(){
        System.out.println("digraph G {");
        for(Edge e: arestas){
            System.out.println(""+ e.origem + "->" + e.destino + "[label=\"" + e.peso + "\"]");
        }
        System.out.println("}");
    }


    // Exemplo de uso
    public static void main(String[] args) {
        BellmanFord grafo = new BellmanFord(5);
        grafo.adicionarAresta(0, 1, 6);
        grafo.adicionarAresta(0, 2, 7);
        grafo.adicionarAresta(1, 2, 8);
        grafo.adicionarAresta(1, 3, 5);
        grafo.adicionarAresta(1, 4, -4);
        grafo.adicionarAresta(2, 3, -3);
        grafo.adicionarAresta(2, 4, 9);
        grafo.adicionarAresta(3, 1, -2);
        grafo.adicionarAresta(4, 0, 2);
        grafo.adicionarAresta(4, 3, 7);

        grafo.mostrar();

        grafo.calcularMenorCaminho(0);
    }
}