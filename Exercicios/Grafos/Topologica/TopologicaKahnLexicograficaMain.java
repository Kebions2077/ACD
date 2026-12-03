package grafos.topologica;

import grafos.Grafo;

public class TopologicaKahnLexicograficaMain {
    public static void main(String[] args) {
        Grafo g = new Grafo(6, true);
        g.adicionarAresta(5, 2);
        g.adicionarAresta(5, 0);
        g.adicionarAresta(4, 0);
        g.adicionarAresta(4, 1);
        g.adicionarAresta(2, 3);
        g.adicionarAresta(3, 1);
        System.out.println("Ordem topológica (Kahn lexicográfica): " + TopologicaKahnLexicografica.kahn(g));
    }
}
