
import java.util.*;

public class OrdenacaoDFS {

    private int vertices;
    private List<List<Integer>> adj;

    public OrdenacaoDFS(int vertices) {
        this.vertices = vertices;
        adj = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            adj.add(new ArrayList<>());
        }
    }

    public void adicionarAresta(int origem, int destino) {
        adj.get(origem).add(destino);
    }

    private void dfs(int atual, boolean[] visitado, Stack<Integer> pilha) {

        visitado[atual] = true;

        for (int vizinho : adj.get(atual)) {

            if (!visitado[vizinho]) {
                dfs(vizinho, visitado, pilha);
            }
        }

        pilha.push(atual);
    }

    public void ordenar() {

        boolean[] visitado = new boolean[vertices];
        Stack<Integer> pilha = new Stack<>();

        for (int i = 0; i < vertices; i++) {

            if (!visitado[i]) {
                dfs(i, visitado, pilha);
            }
        }

        System.out.println("Ordenacao Topologica:");

        while (!pilha.isEmpty()) {
            System.out.print(pilha.pop() + " ");
        }

        System.out.println();
    }
}
