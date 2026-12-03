package ordenacao.heap;

/** Heap sort iterativo, in-place. Complexidade O(n log n). */
public class HeapSortIterativo {

    public static void sort(int[] arr) {
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--) {
            siftDown(arr, n, i);
        }
        for (int fim = n - 1; fim > 0; fim--) {
            troca(arr, 0, fim);
            siftDown(arr, fim, 0);
        }
    }

    private static void siftDown(int[] arr, int tamanho, int i) {
        while (true) {
            int maior = i;
            int esq = 2 * i + 1;
            int dir = 2 * i + 2;
            if (esq < tamanho && arr[esq] > arr[maior]) maior = esq;
            if (dir < tamanho && arr[dir] > arr[maior]) maior = dir;
            if (maior == i) return;
            troca(arr, i, maior);
            i = maior;
        }
    }

    private static void troca(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
}
