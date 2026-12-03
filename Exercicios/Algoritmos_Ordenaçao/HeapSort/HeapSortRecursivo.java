package ordenacao.heap;

/** Heap sort com heapify recursivo, in-place. */
public class HeapSortRecursivo {

    public static void sort(int[] arr) {
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }
        for (int fim = n - 1; fim > 0; fim--) {
            troca(arr, 0, fim);
            heapify(arr, fim, 0);
        }
    }

    private static void heapify(int[] arr, int tamanho, int i) {
        int maior = i;
        int esq = 2 * i + 1;
        int dir = 2 * i + 2;
        if (esq < tamanho && arr[esq] > arr[maior]) maior = esq;
        if (dir < tamanho && arr[dir] > arr[maior]) maior = dir;
        if (maior != i) {
            troca(arr, i, maior);
            heapify(arr, tamanho, maior);
        }
    }

    private static void troca(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
}
