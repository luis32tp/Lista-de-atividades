package Exercicio2;

public class Contato {
    private String nome;
    private String telefone;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        if (telefone != null && telefone.length() >= 8) {
            this.telefone = telefone;
        } else {
            System.out.println("Erro: Número inválido O telefone deve ter pelo menos 8 dígitos.");
        }
    }
}