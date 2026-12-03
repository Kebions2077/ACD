public class Assalariado extends Empregado {
    private double salarioAnual;

    public Assalariado(String nome, double salarioAnual) {
        setNome(nome);
        this.salarioAnual = salarioAnual;
    }

    @Override
    public double pagamentoSemanal(double horasTrabalhadas) {
        return salarioAnual / 52;
    }
}