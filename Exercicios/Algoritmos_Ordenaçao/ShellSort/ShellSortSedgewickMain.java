package ordenacao.shell;

import java.util.Arrays;

public class ShellSortSedgewickMain {
    public static void main(String[] args) {
        int[] vetor = {5, -3, 9, -1, 0, 7, -8, 2};
        System.out.println("Antes:  " + Arrays.toString(vetor));
        ShellSortSedgewick.sort(vetor);
        System.out.println("Depois: " + Arrays.toString(vetor));
    }
}
