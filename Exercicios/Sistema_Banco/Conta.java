public class Conta {
    private int numeroConta;
    private String titular;
    private double saldo;

    public Conta(int numeroConta, String titular) {
        this.numeroConta = numeroConta;
        this.titular = titular;
        this.saldo = 0;
    }

    public int getNumeroConta() { return numeroConta; }
    public String getTitular() { return titular; }
    public double getSaldo() { return saldo; }

    public void setNumeroConta(int numeroConta) { this.numeroConta = numeroConta; }
    public void setTitular(String titular) { this.titular = titular; }

    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de depósito inválido");
            return;
        }
        saldo += valor;
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido");
        } else if (valor > saldo) {
            System.out.println("Saldo insuficiente");
        } else {
            saldo -= valor;
        }
    }

    @Override
    public String toString() {
        return "Titular: " + titular + " | Saldo: R$ " + saldo;
    }
}