import java.util.Arrays;

/**
 * PROBLEMA: ordenar uma lista de números de matrícula (inteiros grandes,
 * de até 9 dígitos) de um sistema acadêmico.
 *
 * Radix Sort LSD é ideal aqui: os números são grandes (um Counting Sort
 * direto gastaria memória demais), mas têm poucos dígitos (d = 9).
 * Complexidade O(d * (n + 10)).
 */
public class RadixSort {

    /** Counting Sort estável usando apenas o dígito da posição 'exp'. */
    private static void countingPorDigito(int[] arr, int exp) {
        int[] saida = new int[arr.length];
        int[] cont = new int[10];

        for (int x : arr) cont[(x / exp) % 10]++;
        for (int i = 1; i < 10; i++) cont[i] += cont[i - 1];
        for (int i = arr.length - 1; i >= 0; i--) {
            saida[--cont[(arr[i] / exp) % 10]] = arr[i];
        }
        System.arraycopy(saida, 0, arr, 0, arr.length);
    }

    /** Radix Sort LSD base 10 para inteiros não negativos (ordena no próprio vetor). */
    public static void sort(int[] arr) {
        if (arr.length < 2) return;
        int max = Arrays.stream(arr).max().getAsInt();
        for (long exp = 1; max / exp > 0; exp *= 10) {
            countingPorDigito(arr, (int) exp);
        }
    }

    public static void main(String[] args) {
        int[] matriculas = {202310457, 201998123, 202412001, 201800045,
                            202310002, 202107788, 999999999, 100000001};

        System.out.println("Matrículas originais:");
        for (int m : matriculas) System.out.println("  " + m);

        sort(matriculas);

        System.out.println("\nMatrículas ordenadas:");
        for (int m : matriculas) System.out.println("  " + m);
    }
}
