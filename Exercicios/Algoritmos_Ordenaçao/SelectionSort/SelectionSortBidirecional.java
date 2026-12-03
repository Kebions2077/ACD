package ordenacao.selection;

/** Selection sort bidirecional: a cada passo coloca o menor no início e o maior no fim. */
public class SelectionSortBidirecional {

    public static void sort(int[] arr) {
        int ini = 0, fim = arr.length - 1;
        while (ini < fim) {
            int min = ini, max = ini;
            for (int k = ini; k <= fim; k++) {
                if (arr[k] < arr[min]) min = k;
                if (arr[k] > arr[max]) max = k;
            }
            troca(arr, ini, min);
            // Se o maior estava na posição ini, ele foi para a posição min após a troca.
            if (max == ini) max = min;
            troca(arr, fim, max);
            ini++;
            fim--;
        }
    }

    private static void troca(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
}
