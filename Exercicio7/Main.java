package Exercicio7;

public class Main {
    public static void main(String[] args) {
        
        Elevador elev = new Elevador(200.0);

        elev.entrar(80.0);
        elev.subir();

        System.out.println("--- Tentativa de Sobrecarga ---");
        elev.entrar(150.0);
        elev.subir();

        elev.sair(50.0);
        elev.subir(); 
    }
}