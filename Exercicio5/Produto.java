package Exercicio5;

public class Produto {
    String nome;
    double precoCusto;
    double precoVenda;
    int qtdEstoque;

    public Produto(String nome, double precoCusto, double precoVenda, int qtdEstoque) {
        this.nome = nome;
        this.precoCusto = precoCusto;
        this.precoVenda = precoVenda;
        this.qtdEstoque = qtdEstoque;
    }

    public double lucroPresumido() {
        return (this.precoVenda - this.precoCusto) * this.qtdEstoque;
    }

    public void vender(int qtd) {
        if (qtd <= this.qtdEstoque) {
            this.qtdEstoque -= qtd;
            System.out.println("Venda de " + qtd + " unidades de '" + this.nome + "' realizada.");
        } else {
            System.out.println("Erro: Estoque insuficiente para '" + this.nome + "'. Disponível: " + this.qtdEstoque);
        }
    }

    public void exibirStatus() {
        System.out.println("Produto: " + this.nome + " | Estoque: " + this.qtdEstoque);
        System.out.printf("Lucro Presumido no estoque: R$ %.2f%n", lucroPresumido());
    }
}