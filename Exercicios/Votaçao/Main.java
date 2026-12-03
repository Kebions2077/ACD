import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Urna u1 = new Urna(0, 0, 0, 0);
        Scanner scan = new Scanner(System.in);
        int op = 0;

        do {
            System.out.println("---------Votação---------");
            System.out.println("1) A");
            System.out.println("2) B");
            System.out.println("3) C");
            System.out.println("4) Branco");
            System.out.println("5) Apurar");
            System.out.println("6) Sair");
            System.out.println("------------------------");
            System.out.print("Vote: ");

            if (!scan.hasNextInt()) {
                System.out.println("Entrada inválida. Digite um número de 1 a 6.");
                scan.next(); // descarta a entrada inválida
                continue;
            }
            op = scan.nextInt();

            switch (op) {
                case 1: u1.votarA(); break;
                case 2: u1.votarB(); break;
                case 3: u1.votarC(); break;
                case 4: u1.votarBranco(); break;
                case 5: u1.apurar(); break;
                case 6: System.out.println("Encerrando..."); break;
                default: System.out.println("Candidato inválido");
            }
        } while (op != 6);

        scan.close();
    }
}