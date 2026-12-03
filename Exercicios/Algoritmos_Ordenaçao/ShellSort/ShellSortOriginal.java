package ordenacao.shell;

/** Shell sort com sequência original de Shell: gaps n/2, n/4, ..., 1. */
public class ShellSortOriginal {

    public static void sort(int[] arr) {
        for (int gap = arr.length / 2; gap > 0; gap /= 2) {
            insercaoComGap(arr, gap);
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
