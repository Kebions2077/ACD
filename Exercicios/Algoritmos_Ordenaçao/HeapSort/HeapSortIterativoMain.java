package ordenacao.heap;

import java.util.Arrays;

public class HeapSortIterativoMain {
    public static void main(String[] args) {
        int[] vetor = {5, -3, 9, -1, 0, 7, -8, 2};
        System.out.println("Antes:  " + Arrays.toString(vetor));
        HeapSortIterativo.sort(vetor);
        System.out.println("Depois: " + Arrays.toString(vetor));
    }
}
