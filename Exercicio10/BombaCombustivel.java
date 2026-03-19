package Exercicio10;

public class BombaCombustivel {
    String tipoCombustivel;
    double valorLitro;
    double quantidadeCombustivel; 

    public BombaCombustivel(String tipo, double valor, double qtdInicial) {
        this.tipoCombustivel = tipo;
        this.valorLitro = valor;
        this.quantidadeCombustivel = qtdInicial;
    }

    public void abastecerPorValor(double valorDinheiro) {
        double litrosParaAbastecer = valorDinheiro / this.valorLitro;

        if (litrosParaAbastecer <= this.quantidadeCombustivel) {
            this.quantidadeCombustivel -= litrosParaAbastecer;
            System.out.printf("Abastecido: %.2f litros de %s.%n", litrosParaAbastecer, this.tipoCombustivel);
            System.out.printf("Estoque restante na bomba: %.2f litros.%n", this.quantidadeCombustivel);
        } else {
            System.out.println("Erro: Combustível insuficiente na bomba para este valor.");
        }
    }

    public void abastecerPorLitro(double litrosDesejados) {
        if (litrosDesejados <= this.quantidadeCombustivel) {
            double valorAPagar = litrosDesejados * this.valorLitro;
            this.quantidadeCombustivel -= litrosDesejados;
            System.out.printf("Abastecido: %.2f litros. Valor a pagar: R$ %.2f%n", litrosDesejados, valorAPagar);
            System.out.printf("Estoque restante na bomba: %.2f litros.%n", this.quantidadeCombustivel);
        } else {
            System.out.println(" Erro: Não há " + litrosDesejados + " litros disponíveis na bomba.");
        }
    }
}