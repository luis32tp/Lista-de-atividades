package Exercicio1;
public class Main {
 public static void main(String[] args){
    Lampada minhaLampada = new Lampada();
    
    minhaLampada.ligar();
    System.out.println("Está ligada? " + minhaLampada.ligada);
    System.out.println("Potência: " + minhaLampada.potencia);

    minhaLampada.desligar();
    System.out.println("Está desligada? " + minhaLampada.ligada);
    System.out.println("Potência: " + minhaLampada.potencia);

    minhaLampada.meialuz();
    System.out.println("Como Está? " + minhaLampada.ligada);
    System.out.println("Potência: " + minhaLampada.potencia);
 }
}