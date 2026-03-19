package Exercicio6;

public class Musica {
    private String titulo;
    private String artista;
    private int duracao; 

    public Musica(String titulo, String artista, int duracao) {
        this.titulo = titulo;
        this.artista = artista;
        this.duracao = duracao;
    }

    public String getDuracaoFormatada() {
        int minutos = this.duracao / 60;
        int segundosRestantes = this.duracao % 60;
        return String.format("%02d:%02d", minutos, segundosRestantes);
    }

    public void exibirDetalhes() {
        System.out.println("Música: " + titulo + " | Artista: " + artista);
        System.out.println("Duração: " + getDuracaoFormatada());
    }
}