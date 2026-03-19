package Exercicio4;

public class Main {
    public static void main(String[] args) {
   
        Conta minhaConta = new Conta(500.00, 1000.00);

        minhaConta.depositar(200.00); // Saldo vai para 700

        minhaConta.sacar(1200.00); 

        System.out.println("---------------------------");
        minhaConta.verificarChequeEspecial();
        
        System.out.println("---------------------------");
        minhaConta.sacar(600.00); 
    }
}