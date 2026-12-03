import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LinkedList<Pessoa> banco = new LinkedList<>();
        Scanner scan = new Scanner(System.in);
        int op = 0;

        while (op != 5) {
            System.out.println("-----------Menu--------");
            System.out.println("1) Cadastrar Pessoa");
            System.out.println("2) Listar Pessoas");
            System.out.println("3) Buscar Pelo Nome");
            System.out.println("4) Remover Pelo Nome");
            System.out.println("5) Sair");
            System.out.println("------------------------");
            System.out.println("Digite uma opção:");
            op = scan.nextInt();
            scan.nextLine();

            switch (op) {
                case 1:
                    System.out.println("Digite o nome:");
                    String nome = scan.nextLine();

                    System.out.println("Digite o CPF:");
                    String cpf = scan.nextLine();

                    System.out.println("Digite a idade:");
                    int idade = scan.nextInt();
                    scan.nextLine();

                    banco.add(new Pessoa(nome, cpf, idade));
                    System.out.println("Pessoa cadastrada com sucesso!");
                    break;

                case 2:
                    if (banco.isEmpty()) {
                        System.out.println("Nenhuma pessoa cadastrada.");
                    } else {
                        for (Pessoa p : banco) {
                            System.out.println(p);
                        }
                    }
                    break;

                case 3: {
                    System.out.println("Digite o nome para fazer a busca:");
                    String nomeBusca = scan.nextLine();
                    boolean encontrado = false;

                    for (Pessoa p : banco) {
                        if (p.getNome().equals(nomeBusca)) {
                            System.out.println(p);
                            encontrado = true;
                        }
                    }
                    if (!encontrado) {
                        System.out.println("Pessoa não encontrada");
                    }
                    break;
                }

                case 4: {
                    System.out.println("Digite o nome da pessoa a ser removida:");
                    String nomeApagar = scan.nextLine();

                    boolean removido = banco.removeIf(p -> p.getNome().equals(nomeApagar));
                    System.out.println(removido ? "Pessoa removida." : "Pessoa não encontrada");
                    break;
                }

                case 5:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida");
            }
        }
        scan.close();
    }
}