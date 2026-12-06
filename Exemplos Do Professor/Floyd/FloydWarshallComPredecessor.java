public class FloydWarshallComPredecessor {

    static final int INF = 999999999; // valor que representa "infinito"

    public static void floydWarshall(int[][] W) {
        int n = W.length;
        int[][] D = new int[n][n];
        Integer[][] P = new Integer[n][n]; // predecessores

        // Inicialização de D e P
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                D[i][j] = W[i][j];
                if (i == j || W[i][j] == INF)
                    P[i][j] = null;
                else
                    P[i][j] = i;
            }
        }
				System.out.println("D(0)\n");
				imprimirMatriz(D);

        // Algoritmo principal
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (D[i][k] + D[k][j] < D[i][j]) {
                        D[i][j] = D[i][k] + D[k][j];
                        P[i][j] = P[k][j];
                    }
                }
            }
						System.out.println("D("+(k+1)+")\n");
						imprimirMatriz(D);
        }

        // Impressão dos resultados
        System.out.println("Matriz de distâncias mínimas (D):");
        imprimirMatriz(D);

        System.out.println("\nMatriz de predecessores (π):");
        imprimirMatrizPredecessores(P);

        // Exemplo: Menor caminho entre todos os pares
				for (int origem = 0; origem<n; origem++)
					for(int destino = 0; destino <n; destino++){
						if (origem != destino){
						  System.out.print("\nCaminho mínimo de " + (origem + 1) + " para " + (destino + 1) + ": ");
						  imprimirCaminho(P, origem, destino);
						  System.out.println();
						}
					}
    }

    // Função auxiliar: imprime matriz de distâncias
    private static void imprimirMatriz(int[][] M) {
        int n = M.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (M[i][j] == INF)
                    System.out.printf("%10s","INF");
                else
                    System.out.printf("%10d", M[i][j]);
            }
            System.out.println();
        }
    }

    // Função auxiliar: imprime matriz de predecessores
    private static void imprimirMatrizPredecessores(Integer[][] P) {
        int n = P.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (P[i][j] == null)
                    System.out.printf("-\t");
                else
                    System.out.print((P[i][j] + 1) + "\t");
            }
            System.out.println();
        }
    }

    // Função auxiliar: imprime caminho de i até j
    private static void imprimirCaminho(Integer[][] P, int i, int j) {
        if (i == j) {
            System.out.print((i + 1) + " ");
        } else if (P[i][j] == null) {
            System.out.print("não existe caminho");
        } else {
            imprimirCaminho(P, i, P[i][j]);
            System.out.print((j + 1) + " ");
        }
    }

    // Exemplo de uso
    public static void main(String[] args) {
        int INF = FloydWarshallComPredecessor.INF;


        int[][] W = {
            {0,   3, 8, INF, -4},
            {INF, 0, INF, 1, 7},
            {INF, 4, 0, INF, INF},
            {2, INF, -5, 0, INF},
						{INF, INF, INF, 6, 0}
        };

/*
        int[][] W = {
            {0,   3, INF, 7},
            {8,   0,   2, INF},
            {5, INF,   0, 1},
            {2, INF, INF, 0}
        };
*/
        floydWarshall(W);
    }
}

