public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Maria", "123.456.789-00");

        Produto arroz = new Produto(Descriçao.ARROZ, Descriçao.ARROZ.getPreço(), 10);
        Produto feijao = new Produto(Descriçao.FEIJAO, Descriçao.FEIJAO.getPreço(), 5);

        Pedido pedido = new Pedido(cliente);
        pedido.adicionarItem(new Item(arroz, 2));
        pedido.adicionarItem(new Item(feijao, 3));
        pedido.setPagamento(Pagamento.PIX);

        System.out.println("Cliente: " + cliente.getNome());
        System.out.printf("Total: R$ %.2f%n", pedido.calcularTotal());
        System.out.println("Pagamento: " + pedido.getPagamento());
    }
}