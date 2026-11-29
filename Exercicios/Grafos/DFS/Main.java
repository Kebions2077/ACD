
public class Main {

    public static void main(String[] args) {

        OrdenacaoDFS grafo = new OrdenacaoDFS(6);

        grafo.adicionarAresta(5, 2);
        grafo.adicionarAresta(5, 0);
        grafo.adicionarAresta(4, 0);
        grafo.adicionarAresta(4, 1);
        grafo.adicionarAresta(2, 3);
        grafo.adicionarAresta(3, 1);

        grafo.ordenar();
    }
}
