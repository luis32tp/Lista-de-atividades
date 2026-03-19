package Exercicio1;
/*Crie uma classe Lampada com:
• Atributo: ligada (boolean) e potencia (int).
• Métodos: ligar(), desligar() e meiaLuz().
• No main, teste o estado da lâmpada após chamar os
métodos.*/

public class Lampada {
    boolean ligada;
    int potencia;

    void ligar(){
        ligada = true;
    
        potencia = 100;
        System.err.println("Ligando ");
    }
    void desligar(){
        ligada = false;
        potencia = 0;
        System.out.println("Desligando");
    }
      void meialuz(){
        ligada = true;
        potencia = 50;
         System.out.println("Meia Luz");
     }
    
}
