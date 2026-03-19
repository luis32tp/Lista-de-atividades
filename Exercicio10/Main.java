package Exercicio10;

public class Main {
    public static void main(String[] args) {
        BombaCombustivel bomba = new BombaCombustivel("Gasolina", 5.80, 100.0);

        System.out.println(" Cliente 1 (R$ 100,00) ");
        bomba.abastecerPorValor(100.00);

        System.out.println("\nCliente 2 (20 Litros) ");
        bomba.abastecerPorLitro(20.0);

        System.out.println("\n Cliente 3 ");
        bomba.abastecerPorLitro(1000.0);
    }
}