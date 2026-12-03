package ordenacao.shell;

/** Shell sort com sequência de Sedgewick: 1, 8, 23, 77, 281, ... (4^(i+1) + 3*2^i + 1). */
public class ShellSortSedgewick {

    public static void sort(int[] arr) {
        int n = arr.length;
        int[] gaps = new int[64];
        int cnt = 0;
        gaps[cnt++] = 1;
        for (int i = 0; ; i++) {
            long g = (1L << (2 * (i + 1))) + 3L * (1L << i) + 1;
            if (g >= n) break;
            gaps[cnt++] = (int) g;
        }
        for (int k = cnt - 1; k >= 0; k--) {
            insercaoComGap(arr, gaps[k]);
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
