import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * PROBLEMA: ordenar as alturas (em metros, números decimais) de um grupo
 * de pessoas e identificar a mais baixa e a mais alta.
 *
 * Bucket Sort é ideal aqui: os valores são reais e bem distribuídos num
 * intervalo, então dividi-los em baldes deixa cada balde pequeno.
 * Complexidade média O(n + k).
 */
public class BucketSort {

    /** Bucket Sort para números reais quaisquer. */
    public static double[] sort(double[] arr) {
        int n = arr.length;
        if (n < 2) return arr.clone();

        double min = Arrays.stream(arr).min().getAsDouble();
        double max = Arrays.stream(arr).max().getAsDouble();
        if (min == max) return arr.clone();

        double tamanhoBalde = (max - min) / n;

        List<List<Double>> baldes = new ArrayList<>();
        for (int i = 0; i < n; i++) baldes.add(new ArrayList<>());

        for (double x : arr) {
            int i = Math.min((int) ((x - min) / tamanhoBalde), n - 1);
            baldes.get(i).add(x);
        }

        double[] saida = new double[n];
        int k = 0;
        for (List<Double> balde : baldes) {
            Collections.sort(balde);          // cada balde é pequeno
            for (double x : balde) saida[k++] = x;
        }
        return saida;
    }

    public static void main(String[] args) {
        double[] alturas = {1.75, 1.62, 1.88, 1.55, 1.70, 1.93, 1.67, 1.81, 1.58, 1.74};

        System.out.println("Alturas originais: " + Arrays.toString(alturas));

        double[] ordenadas = sort(alturas);
        System.out.println("Alturas ordenadas: " + Arrays.toString(ordenadas));

        System.out.printf("%nMais baixa: %.2f m%n", ordenadas[0]);
        System.out.printf("Mais alta : %.2f m%n", ordenadas[ordenadas.length - 1]);
    }
}
