package ordenacao.merge;

import java.util.Arrays;

public class MergeSortGenericoMain {
    public static void main(String[] args) {
        Integer[] vetor = {5, -3, 9, -1, 0, 7, -8, 2};
        System.out.println("Antes:  " + Arrays.toString(vetor));
        MergeSortGenerico.sort(vetor);
        System.out.println("Depois: " + Arrays.toString(vetor));
    }
}
