package Exercicio7;

public class Elevador {
    int andarAtual = 0;
    double pesoAtual = 0.0;
    double pesoMaximo;

    public Elevador(double pesoMaximo) {
        this.pesoMaximo = pesoMaximo;
    }

    public void entrar(double pesoPessoa) {
        this.pesoAtual += pesoPessoa;
        System.out.println("Pessoa de " + pesoPessoa + "kg entrou. Peso total: " + this.pesoAtual + "kg.");
        
        if (this.pesoAtual > this.pesoMaximo) {
            System.out.println("ALERTA: SOBRECARGA DETECTADA!");
        }
    }

    public void sair(double pesoPessoa) {
        if (pesoPessoa <= this.pesoAtual) {
            this.pesoAtual -= pesoPessoa;
            System.out.println("Pessoa de " + pesoPessoa + "kg saiu. Peso total: " + this.pesoAtual + "kg.");
        }
    }

    public void subir() {
        if (this.pesoAtual > this.pesoMaximo) {
            System.out.println("ERRO: O elevador não pode subir");
        } else {
            this.andarAtual++;
            System.out.println("Subindo... Andar atual: " + this.andarAtual);
        }
    }
}