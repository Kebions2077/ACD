import java.util.Arrays;

/**
 * PROBLEMA: ordenar as notas inteiras (0 a 100) de uma turma e mostrar
 * quantos alunos tiraram cada nota.
 *
 * Counting Sort é ideal aqui: o intervalo de valores (k = 101) é pequeno
 * perto da quantidade de alunos (n). Complexidade O(n + k).
 */
public class CountingSort {

    /** Counting Sort estável para inteiros dentro de [min, max]. */
    public static int[] sort(int[] arr, int min, int max) {
        int[] cont = new int[max - min + 1];
        for (int x : arr) cont[x - min]++;

        for (int i = 1; i < cont.length; i++) cont[i] += cont[i - 1];

        int[] saida = new int[arr.length];
        for (int i = arr.length - 1; i >= 0; i--) {
            saida[--cont[arr[i] - min]] = arr[i];
        }
        return saida;
    }

    public static void main(String[] args) {
        int[] notas = {87, 45, 92, 100, 45, 78, 0, 63, 87, 92, 55, 78, 87, 30, 100};

        System.out.println("Notas originais : " + Arrays.toString(notas));

        int[] ordenadas = sort(notas, 0, 100);
        System.out.println("Notas ordenadas : " + Arrays.toString(ordenadas));

        // Frequência de cada nota (subproduto natural do algoritmo)
        int[] freq = new int[101];
        for (int n : notas) freq[n]++;
        System.out.println("\nNota -> quantidade de alunos");
        for (int nota = 0; nota <= 100; nota++) {
            if (freq[nota] > 0) System.out.println(nota + " -> " + freq[nota]);
        }
    }
}
