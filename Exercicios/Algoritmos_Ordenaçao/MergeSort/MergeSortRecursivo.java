package ordenacao.merge;

/** Merge sort top-down (recursivo) com array auxiliar. O(n log n). */
public class MergeSortRecursivo {

    public static void sort(int[] arr) {
        if (arr.length < 2) return;
        int[] aux = new int[arr.length];
        sort(arr, aux, 0, arr.length - 1);
    }

    private static void sort(int[] arr, int[] aux, int ini, int fim) {
        if (ini >= fim) return;
        int meio = ini + (fim - ini) / 2;
        sort(arr, aux, ini, meio);
        sort(arr, aux, meio + 1, fim);
        intercala(arr, aux, ini, meio, fim);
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
