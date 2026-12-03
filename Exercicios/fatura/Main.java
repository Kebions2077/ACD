package teste.fatura;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int op = 0;
        Scanner scan = new Scanner(System.in);
        Cliente c1 = new Cliente();
        Fatura fa1 = new Fatura();

        c1.cadastro(scan);
        fa1.setNomeCliente(c1.getNome());

        while (op != 4) {
            System.out.println("---------------------------------------");
            System.out.println("1-Adicionar Item");
            System.out.println("2-Visualizar Fatura");
            System.out.println("3-Pagar Fatura");
            System.out.println("4-Sair");
            System.out.println("---------------------------------------");

            System.out.println("Digite sua opção:");
            op = scan.nextInt();
            scan.nextLine();

            switch (op) {
                case 1:
                    System.out.println("----------Adicionar Item------------");
                    Item novoItem = new Item();
                    novoItem.adicionar(scan);
                    fa1.adicionarItem(novoItem);
                    break;

                case 2:
                    fa1.resumo();
                    break;

                case 3:
                    System.out.println("Digite o valor do pagamento:");
                    float pagamento = scan.nextFloat();
                    scan.nextLine();
                    fa1.pagarFatura(pagamento);
                    break;

                case 4:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção Inválida");
                    break;
            }
        }
        scan.close();
    }
}