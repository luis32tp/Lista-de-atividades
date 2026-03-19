package Exercicio3;

public class Termometro {
    double temperaturaAtual;

    public void aumentarTemp(double valor) {
        this.temperaturaAtual += valor;
        System.out.println("Temperatura aumentada em " + valor + "°C.");
    }
    
    public void diminuirTemp(double valor) {
        this.temperaturaAtual -= valor;
        System.out.println("Temperatura diminuída em " + valor + "°C.");
    }

    public double exibirFahrenheit() {
        return (this.temperaturaAtual * 1.8) + 32;
    }
}