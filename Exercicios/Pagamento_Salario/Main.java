import java.util.Scanner;

public class Main {
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("===================================");
        System.out.println("--------- Calculo Salario ---------");
        System.out.println("1) Horista");
        System.out.println("2) Assalariado");
        System.out.println("3) Gerente");
        System.out.println("===================================");
        System.out.print("Digite o tipo de empregado: ");

        int op = lerInteiro();

        switch (op) {
            case 1: {
                System.out.println("\n--- HORISTA ---");
                System.out.print("Digite o nome: ");
                String nome = lerTexto();
                System.out.print("Digite o salário por hora: ");
                double salarioHora = lerDouble();
                System.out.print("Digite as horas trabalhadas: ");
                double horas = lerDouble();

                Horista h = new Horista(nome, salarioHora);
                System.out.println("\nEmpregado: " + h.getNome());
                System.out.printf("Pagamento semanal: R$ %.2f%n", h.pagamentoSemanal(horas));
                break;
            }

            case 2: {
                System.out.println("\n--- ASSALARIADO ---");
                System.out.print("Digite o nome: ");
                String nome = lerTexto();
                System.out.print("Digite o salário anual: ");
                double salarioAnual = lerDouble();

                Assalariado a = new Assalariado(nome, salarioAnual);
                System.out.println("\nEmpregado: " + a.getNome());
                System.out.printf("Pagamento semanal: R$ %.2f%n", a.pagamentoSemanal(0));
                break;
            }

            case 3: {
                System.out.println("\n--- GERENTE ---");
                System.out.print("Digite o nome: ");
                String nome = lerTexto();
                System.out.print("Digite o salário anual: ");
                double salarioAnual = lerDouble();
                System.out.print("Digite o bônus semanal: ");
                double bonus = lerDouble();

                Gerente g = new Gerente(nome, salarioAnual, bonus);
                System.out.println("\nGerente: " + g.getNome());
                System.out.printf("Pagamento semanal: R$ %.2f%n", g.pagamentoSemanal(0));
                break;
            }

            default:
                System.out.println("Opção inválida!");
        }

        sc.close();
    }

    private static String lerTexto() {
        return sc.nextLine().trim();
    }

    private static double lerDouble() {
        return Double.parseDouble(sc.nextLine().trim().replace(",", "."));
    }

    private static int lerInteiro() {
        return Integer.parseInt(sc.nextLine().trim());
    }
}