package ordenacao.shell;

/** Shell sort com sequência de Knuth: h = 3h + 1 (1, 4, 13, 40, ...). */
public class ShellSortKnuth {

    public static void sort(int[] arr) {
        int n = arr.length;
        int h = 1;
        while (h < n / 3) {
            h = 3 * h + 1;
        }
        for (; h > 0; h /= 3) {
            insercaoComGap(arr, h);
        }
    }

    private static void insercaoComGap(int[] arr, int gap) {
        for (int i = gap; i < arr.length; i++) {
            int temp = arr[i];
            int j = i;
            while (j >= gap && arr[j - gap] > temp) {
                arr[j] = arr[j - gap];
                j -= gap;
            }
            arr[j] = temp;
        }
    }
}
