package Exercicio4;

public class Conta {
    private double saldo;
    private double limite;

    public Conta(double saldoInicial, double limiteInicial) {
        this.saldo = saldoInicial;
        this.limite = limiteInicial;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.println("Depósito de R$ " + valor + " realizado.");
        }
    }

    public void sacar(double valor) {
        if (valor <= (this.saldo + this.limite)) {
            this.saldo -= valor;
            System.out.println("Saque de R$ " + valor + " realizado.");
        } else {
            System.out.println("Erro: Saldo e limite insuficientes para o saque de R$ " + valor);
        }
    }

    public void verificarChequeEspecial() {
        System.out.println("Saldo Atual: R$ " + this.saldo);
        if (this.saldo < 0) {
            System.out.println("Você está usando o CHEQUE ESPECIAL.");
        } else {
            System.out.println("Você NÃO está usando o cheque especial.");
        }
    }
}
