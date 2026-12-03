public class Horista extends Empregado {
    private double salarioHora;

    public Horista(String nome, double salarioHora) {
        setNome(nome);
        this.salarioHora = salarioHora;
    }

    @Override
    public double pagamentoSemanal(double horasTrabalhadas) {
        if (horasTrabalhadas <= 40) {
            return horasTrabalhadas * salarioHora;
        } else {
            double horasExtras = horasTrabalhadas - 40;
            return (40 * salarioHora) + (horasExtras * salarioHora * 1.5);
        }
    }
}