package Exercicio3;

public class Main {
    public static void main(String[] args) {
        Termometro term = new Termometro();

        term.temperaturaAtual = 25.0; 
        System.out.println("Temperatura inicial: " + term.temperaturaAtual + "°C");

        term.aumentarTemp(10.0);
        term.diminuirTemp(2.5);  

        System.out.println(" Resultado Final");
        System.out.println("Temperatura em Celsius: " + term.temperaturaAtual + "°C");
    }
}