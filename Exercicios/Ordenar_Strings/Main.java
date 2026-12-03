import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> textos = new ArrayList<>();

        System.out.print("Quantas strings deseja ordenar? ");
        int quantidade = Integer.parseInt(sc.nextLine().trim());

        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Digite a string " + i + ": ");
            textos.add(sc.nextLine());
        }

        Collections.sort(textos, String.CASE_INSENSITIVE_ORDER);

        System.out.println("\nStrings ordenadas:");
        for (String s : textos) {
            System.out.println(s);
        }

        sc.close();
    }
}