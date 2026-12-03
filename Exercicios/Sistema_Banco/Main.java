import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LinkedList<Conta> bancoContas = new LinkedList<>();
        Scanner scan = new Scanner(System.in);
        int op = 0;

        while (op != 6) {
            System.out.println("------------------------------");
            System.out.println("1) Criar conta");
            System.out.println("2) Listar contas");
            System.out.println("3) Depositar");
            System.out.println("4) Sacar");
            System.out.println("5) Consultar saldo");
            System.out.println("6) Sair");
            System.out.println("------------------------------");
            System.out.print("Digite uma opção: ");

            if (!scan.hasNextInt()) {
                System.out.println("Opção inválida");
                scan.next();
                continue;
            }
            op = scan.nextInt();
            scan.nextLine(); // consome o resto da linha

            switch (op) {
                case 1: {
                    System.out.print("Digite o nome do titular: ");
                    String titular = scan.nextLine();
                    System.out.print("Digite o número da conta: ");
                    int numero = scan.nextInt();
                    scan.nextLine();
                    bancoContas.add(new Conta(numero, titular));
                    System.out.println("Conta criada com sucesso.");
                    break;
                }

                case 2: {
                    if (bancoContas.isEmpty()) {
                        System.out.println("Nenhuma conta cadastrada.");
                    }
                    for (Conta conta : bancoContas) {
                        System.out.println(conta);
                    }
                    break;
                }

                case 3: {
                    Conta conta = buscarConta(scan, bancoContas);
                    if (conta != null) {
                        System.out.print("Valor do depósito: ");
                        double valor = scan.nextDouble();
                        scan.nextLine();
                        conta.depositar(valor);
                        System.out.println("Depósito realizado.");
                    }
                    break;
                }

                case 4: {
                    Conta conta = buscarConta(scan, bancoContas);
                    if (conta != null) {
                        System.out.print("Valor do saque: ");
                        double valor = scan.nextDouble();
                        scan.nextLine();
                        conta.sacar(valor);
                    }
                    break;
                }

                case 5: {
                    Conta conta = buscarConta(scan, bancoContas);
                    if (conta != null) {
                        System.out.println("Saldo: R$ " + conta.getSaldo());
                    }
                    break;
                }

                case 6:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida");
            }
        }

        scan.close();
    }

    private static Conta buscarConta(Scanner scan, LinkedList<Conta> lista) {
        System.out.print("Digite o número da conta: ");
        int numero = scan.nextInt();
        scan.nextLine();
        for (Conta c : lista) {
            if (c.getNumeroConta() == numero) {
                return c;
            }
        }
        System.out.println("Conta não encontrada.");
        return null;
    }
}