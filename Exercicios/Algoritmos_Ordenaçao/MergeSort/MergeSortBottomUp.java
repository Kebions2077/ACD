package ordenacao.merge;

/** Merge sort bottom-up (iterativo): intercala blocos de tamanho 1, 2, 4, ... */
public class MergeSortBottomUp {

    public static void sort(int[] arr) {
        int n = arr.length;
        int[] aux = new int[n];
        for (int tam = 1; tam < n; tam *= 2) {
            for (int ini = 0; ini < n - tam; ini += 2 * tam) {
                int meio = ini + tam - 1;
                int fim = Math.min(ini + 2 * tam - 1, n - 1);
                intercala(arr, aux, ini, meio, fim);
            }
        }
    }

    private static void intercala(int[] arr, int[] aux, int ini, int meio, int fim) {
        System.arraycopy(arr, ini, aux, ini, fim - ini + 1);
        int i = ini, j = meio + 1, k = ini;
        while (i <= meio && j <= fim) {
            arr[k++] = aux[i] <= aux[j] ? aux[i++] : aux[j++];
        }
        while (i <= meio) arr[k++] = aux[i++];
        while (j <= fim) arr[k++] = aux[j++];
    }
}
