import java.util.Stack;

public class Digraph {
		static Integer INF = 12345678;
		private Integer weights[][]; // pesos (representa o dígrafo)
		private Integer pred[][]; // predecessores
		private Integer D_CF[][]; // Distancia D(caminho mínimo), 
															// Capacidade de fluxo - cf (fluxo máximo)
		private Integer F[][]; // fluxo - f (fluxo máximo)

		public Digraph (int N){
			this.weights = new Integer[N][N];
			this.pred = new Integer[N][N];
			this.D_CF = new Integer[N][N];
			this.F = new Integer[N][N];
		}
		

		public Digraph (Integer N[][]){
			this.weights = N;
			int n = N[0].length;
			this.pred = new Integer[n][n];
			this.D_CF = new Integer[n][n];
			this.F = new Integer[n][n];
		}
		
		
	public void floydWarshall() {
		Integer[][] W = this.weights;// matriz de pesos das arestas
		Integer[][] D = this.D_CF;   // matriz com distâncias caminhos + curtos
    Integer[][] P = this.pred;   // natriz com predecessores dos caminhos + curtos

		/*1. n ← número de linhas de W */
		int n = this.weights[0].length;
		// Inicialização de D e P
		/*2. D ← W        // D(0) = W */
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

		// Algoritmo Floyd-warshall
		for (int k = 0; k < n; k++) {	
		/*3. para k ← 1 até n faça */
			for (int i = 0; i < n; i++) {	
		/*4.   para i ← 1 até n faça */
				for (int j = 0; j < n; j++) {	
		/*5.     para j ← 1 até n faça */
					if (D[i][k] + D[k][j] < D[i][j]) {
		/*6.       se D[i, k] + D[k, j] < D[i, j] então */
						D[i][j] = D[i][k] + D[k][j];
		/*7.         D[i, j] ← D[i, k] + D[k, j] */
						P[i][j] = P[k][j];
					}
				}
			}
			//D mantém a k-ésima versão de D --> D(k)
			System.out.println("D("+(k+1)+")\n");
			imprimirMatriz(D);
		}
    // Impressão dos resultados
    // D mantém a n-ésima versão (e final) de D --> D(n)
    /*8. retornar D(n) */
		System.out.println("Matriz de distâncias mínimas (D):");
		imprimirMatriz(D);
		System.out.println("\nMatriz de predecessores (π):");
		imprimirMatrizPredecessores(P);

    // Exemplo: Menor caminho entre todos os pares
		for (int origem = 0; origem<n; origem++){
			for(int destino = 0; destino <n; destino++){
				if (origem != destino){
					System.out.print("\nCaminho mínimo de " + (origem) 
														+ " para " + (destino) + "(" 
														+ D[origem][destino] +"): ");
					imprimirCaminho(P, origem, destino);
					System.out.println();
				}
			}
		}
	}
		
	/* Busca um caminho aumentador usando DFS */
	public boolean dfs(Integer rGraph[][], int s, int t, int parent[], int V) {
		boolean visited[] = new boolean[V];
		Stack<Integer> stack = new Stack<>();
		stack.push(s);
		visited[s] = true;
		parent[s] = -1;
		while (!stack.isEmpty()) {
			int u = stack.pop();
			for (int v = 0; v < V; v++) {
				if (!visited[v] && rGraph[u][v] > 0) {
					if (v == t) {
						parent[v] = u;
						return true;
					}
					stack.push(v);
					parent[v] = u;
					visited[v] = true;
				}
			}
		}
    return false;
	}

	/* Implementação do algoritmo Ford-Fulkerson */
	// --> FORD-FULKERSON(G, s, t)
	public int fordFulkerson(int s, int t) {
		int u, v, V = this.weights[0].length;
		Integer F[][] = this.F;
		Integer CF[][] = this.D_CF; // CF - matriz com capacidades
		/*1.	for cada aresta (u, v) ∈ G.E */
		/*2.		(u, v).f = 0 */
		for (u = 0; u < V; u++){
			for (v = 0; v < V; v++){ 
				F[u][v] = 0; // F - matriz dos fluxos
				//F[v][u] = 0;
				CF[u][v] = this.weights[u][v]; // CF - matriz com capacidades
			}
		}
		int parent[] = new int[V];	// vai manter o caminho aumentador
		int max_flow = 0;		// fluxo máximo para a rede representada por CF
		/*3.	while existir um caminho p de s a t na rede residual Gf */
		while (dfs(CF, s, t, parent, V)) { // verifica se ∃ um caminho aumentador (do fluxo da rede).
			Integer cf_p = Integer.MAX_VALUE; // fluxo mínimo do caminho (path) 'p'
			// Determina a capacidade mínima no caminho 'p'
		/*4.		cf(p) = min{cf(u, v) : (u, v) está em p} */
			for (v = t; v != s; v = parent[v]) {
				u = parent[v];
				cf_p = Math.min(cf_p, CF[u][v]);
			}
			// Atualiza as capacidades residuais
		/*5.		for cada aresta (u, v) em p */
		/*6.			if (u, v) ∈ G.E */
		/*7.				(u, v).f = (u, v).f + cf(p) */
		/*8.			else (v, u).f = (v, u).f – cf(p) */
			for (v = t; v != s; v = parent[v]) {
				u = parent[v];
				F[u][v] += cf_p;
				F[v][u] = -F[u][v];
				CF[u][v]-= cf_p;		// cf(u,v) = c(u,v)-f(u,v)
				CF[v][u]+= cf_p;
			}
		/*9.	return f 		// rGraph representa cf e f */
			max_flow += cf_p;
            
		// Imprime o caminho aumentador considerado na iteração.
			StringBuilder str = new StringBuilder("");
			str.insert(0,t);
			for (v = t; v != s; v = parent[v]) str.insert(0,parent[v]+" ");
			str.append(" (com fluxo " + cf_p +")");
			System.out.println("Caminho aumentador: " + str);
		}
		System.out.println("Matriz F (fluxo):");
		imprimirMatriz(F);
		System.out.println("Matriz CF (capacidade de fluxo) - residual:");
		imprimirMatriz(CF);

		return max_flow;
	}
	
	// Método auxiliar: imprime matriz de adjacência
	private static void imprimirMatriz(Integer[][] M) {
		int n = M.length;
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				if (Math.abs(M[i][j]-INF) < 10) //(M[i][j] == INF)
					System.out.printf(" %4s","∞");
				else
					System.out.printf(" %4d", M[i][j]);
			}
			System.out.println();
		}
	}

	// Método auxiliar: imprime matriz de predecessores
	private static void imprimirMatrizPredecessores(Integer[][] P) {
		int n = P.length;
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				if (P[i][j] == null)
					System.out.printf(" %4s","-");
				else
					System.out.printf(" %4d", P[i][j]);
			}
			System.out.println();
		}
	}

	// Método auxiliar: imprime caminho de i até j
	private static void imprimirCaminho(Integer[][] P, int i, int j) {
		if (i == j) {
			System.out.print((i) + " ");
		} 
		else 
			if (P[i][j] == null) {
				System.out.print("não existe caminho");
			} 
			else {
				imprimirCaminho(P, i, P[i][j]);
				System.out.print((j) + " ");
			}
	}

	private static String imprimirGrafoGraphviz(Integer[][] M) {
		int n = M.length;
		StringBuilder str = new StringBuilder("digraph g{\n\trankdir=\"LR\"\n");
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				if ((i==j)||(M[i][j]==0)||(Math.abs(M[i][j]-INF) < 10)); //(M[i][j] == INF)
				else{
					str.append("\t"+i+"->"+j+"[label=\"" + M[i][j] + "\"]\n");
				}
			}
		}
		str.append("}");
		return str.toString();
	}
    

	public static void main(String[] args) {
		Integer graph[][] = new Integer[][]{
		// Exemplo: rede com 6 vértices (0 = fonte, 5 = sorvedouro)
/*
			{0, 10, 5, 0},
			{0, 0, 15, 10},
			{0, 0, 0, 10},
			{0, 0, 0, 0}
		};
*/
/*
			{0, 16, 13, 0, 0, 0},
			{0, 0, 0, 12, 0, 0},
			{0, 4, 0, 0, 14, 0},
			{0, 0, 9, 0, 0, 20},
			{0, 0, 0, 7, 0, 4},
			{0, 0, 0, 0, 0, 0}
		};
*/
///*
			{0, 7, 0, 0, 4, 0},
			{0, 0, 5, 3, 0, 0},
			{0, 0, 0, 0, 0, 8},
			{0, 0, 3, 0, 0, 5},
			{0, 3, 0, 2, 0, 0},
			{0, 0, 0, 0, 0, 0}
		};
//*/ 
		Digraph d = new Digraph (graph);
		System.out.println("\nFluxo Máximo em Redes (Ford-Fulkerson):");
		System.out.println("Grafo: matriz de adjacência");
		imprimirMatriz(graph);
		System.out.println("O fluxo máximo entre 0(s) e 5(t) é " + d.fordFulkerson(0, 5));
		System.out.println(imprimirGrafoGraphviz(graph));
        
    /*    
        Integer[][] W = {
            {0  ,   3,   8, INF,  -4},
            {INF,   0, INF,   1,   7},
            {INF,   4,   0, INF, INF},
            {2  , INF,  -5,   0, INF},
						{INF, INF, INF,   6,   0}
        };
        d = new Digraph (W);
        System.out.println("\n\nCaminhos mínimos todos pares (Floyd-Warshall):");
        System.out.println("Grafo: matriz de adjacência");
        imprimirMatriz(W);
        d.floydWarshall();
        System.out.println(imprimirGrafoGraphviz(W));
    */
	}
}

