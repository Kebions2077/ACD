
import java.util.*;

public class Ordenacao {

    private List<List<Integer>> grafo;
    private boolean[] visitado;
    private Stack<Integer> pilha;

    public Ordenacao(int vertices) {
        grafo = new ArrayList<>();
        visitado = new boolean[vertices];
        pilha = new Stack<>();

        for (int i = 0; i < vertices; i++) {
            grafo.add(new ArrayList<>());
        }
    }

    public void adicionarAresta(int origem, int destino) {
        grafo.get(origem).add(destino);
    }

    private void dfs(int vertice) {
        visitado[vertice] = true;

        for (int vizinho : grafo.get(vertice)) {
            if (!visitado[vizinho]) {
                dfs(vizinho);
            }
        }

        pilha.push(vertice);
    }

    public void ordenar() {
        for (int i = 0; i < visitado.length; i++) {
            if (!visitado[i]) {
                dfs(i);
            }
        }

        while (!pilha.isEmpty()) {
            System.out.print(pilha.pop() + " ");
        }
    }
}
