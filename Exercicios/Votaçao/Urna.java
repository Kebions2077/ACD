public class Urna {
    private int A, B, C, branco;

    public Urna(int A, int B, int C, int branco) {
        this.A = A;
        this.B = B;
        this.C = C;
        this.branco = branco;
    }

    public int getA() { return A; }
    public int getB() { return B; }
    public int getC() { return C; }
    public int getBranco() { return branco; }

    public void votarA() { A++; }
    public void votarB() { B++; }
    public void votarC() { C++; }
    public void votarBranco() { branco++; }

    public void apurar() {
        int max = Math.max(A, Math.max(B, C));
        int quantosComMax = 0;
        if (A == max) quantosComMax++;
        if (B == max) quantosComMax++;
        if (C == max) quantosComMax++;

        if (max == 0) {
            System.out.println("-------------Nenhum voto registrado-------------");
        } else if (quantosComMax > 1) {
            System.out.println("-------------Empate-------------");
        } else if (A == max) {
            System.out.println("-------------Vencedor: Candidato A-------------");
        } else if (B == max) {
            System.out.println("-------------Vencedor: Candidato B-------------");
        } else {
            System.out.println("-------------Vencedor: Candidato C-------------");
        }

        System.out.println("Total de votos:");
        System.out.println("A=" + A);
        System.out.println("B=" + B);
        System.out.println("C=" + C);
        System.out.println("Branco=" + branco);
    }
}