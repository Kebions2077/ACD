package ordenacao.selection;

import java.util.Arrays;

public class SelectionSortBidirecionalMain {
    public static void main(String[] args) {
        int[] vetor = {5, -3, 9, -1, 0, 7, -8, 2};
        System.out.println("Antes:  " + Arrays.toString(vetor));
        SelectionSortBidirecional.sort(vetor);
        System.out.println("Depois: " + Arrays.toString(vetor));
    }
}
