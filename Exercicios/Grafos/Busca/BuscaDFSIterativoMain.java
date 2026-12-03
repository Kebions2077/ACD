package grafos.busca;

import grafos.Grafo;

public class BuscaDFSIterativoMain {
    public static void main(String[] args) {
        Grafo g = new Grafo(7, false);
        g.adicionarAresta(0, 1);
        g.adicionarAresta(0, 2);
        g.adicionarAresta(1, 3);
        g.adicionarAresta(2, 4);
        g.adicionarAresta(4, 5);
        System.out.println("Ordem DFS iterativa a partir de 0: " + BuscaDFSIterativo.dfs(g, 0));
    }
}
