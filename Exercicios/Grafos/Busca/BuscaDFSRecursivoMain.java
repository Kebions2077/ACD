package grafos.busca;

import grafos.Grafo;

public class BuscaDFSRecursivoMain {
    public static void main(String[] args) {
        Grafo g = new Grafo(7, false);
        g.adicionarAresta(0, 1);
        g.adicionarAresta(0, 2);
        g.adicionarAresta(1, 3);
        g.adicionarAresta(2, 4);
        g.adicionarAresta(4, 5);
        System.out.println("Ordem DFS recursiva a partir de 0: " + BuscaDFSRecursivo.dfs(g, 0));
    }
}
