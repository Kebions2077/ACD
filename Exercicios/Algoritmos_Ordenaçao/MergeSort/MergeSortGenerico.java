package ordenacao.merge;

import java.util.Arrays;

/** Merge sort genérico para qualquer tipo Comparable (ex.: Integer, String). */
public class MergeSortGenerico {

    public static <T extends Comparable<T>> void sort(T[] arr) {
        if (arr.length < 2) return;
        T[] aux = Arrays.copyOf(arr, arr.length);
        sort(arr, aux, 0, arr.length - 1);
    }

    private static <T extends Comparable<T>> void sort(T[] arr, T[] aux, int ini, int fim) {
        if (ini >= fim) return;
        int meio = ini + (fim - ini) / 2;
        sort(arr, aux, ini, meio);
        sort(arr, aux, meio + 1, fim);
        intercala(arr, aux, ini, meio, fim);
    }

    private static <T extends Comparable<T>> void intercala(T[] arr, T[] aux, int ini, int meio, int fim) {
        System.arraycopy(arr, ini, aux, ini, fim - ini + 1);
        int i = ini, j = meio + 1, k = ini;
        while (i <= meio && j <= fim) {
            arr[k++] = aux[i].compareTo(aux[j]) <= 0 ? aux[i++] : aux[j++];
        }
        while (i <= meio) arr[k++] = aux[i++];
        while (j <= fim) arr[k++] = aux[j++];
    }
}
