package ordenacao.heap;

import java.util.Arrays;

public class HeapSortPriorityQueueMain {
    public static void main(String[] args) {
        int[] vetor = {5, -3, 9, -1, 0, 7, -8, 2};
        System.out.println("Antes:  " + Arrays.toString(vetor));
        HeapSortPriorityQueue.sort(vetor);
        System.out.println("Depois: " + Arrays.toString(vetor));
    }
}
