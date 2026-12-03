package ordenacao.selection;

/** Selection sort estável: em vez de trocar, desloca os elementos para abrir espaço para o mínimo. */
public class SelectionSortEstavel {

    public static void sort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int min = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[min]) min = j;
            }
            int valor = arr[min];
            for (int k = min; k > i; k--) {
                arr[k] = arr[k - 1];
            }
            arr[i] = valor;
        }
    }
}
