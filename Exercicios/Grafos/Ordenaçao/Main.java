
public class Main {

    public static void main(String[] args) {

        Ordenacao g = new Ordenacao(4);

        g.adicionarAresta(0, 1);
        g.adicionarAresta(0, 2);
        g.adicionarAresta(1, 3);
        g.adicionarAresta(2, 3);

        System.out.println("Ordenacao:");

        g.ordenar();
    }
}
