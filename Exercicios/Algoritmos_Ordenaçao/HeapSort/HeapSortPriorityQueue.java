package ordenacao.heap;

import java.util.PriorityQueue;

/** Heap sort usando java.util.PriorityQueue (min-heap). Não é in-place: usa O(n) extra. */
public class HeapSortPriorityQueue {

    public static void sort(int[] arr) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int x : arr) {
            pq.offer(x);
        }
        for (int i = 0; i < arr.length; i++) {
            arr[i] = pq.poll();
        }
    }
}
