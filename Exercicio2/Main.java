package Exercicio2;

public class Main {
    public static void main(String[] args) {
        Contato c1 = new Contato();

        c1.setNome("Luis Molon");
        c1.setTelefone("99887766"); 

        System.out.println("Contato criado:");
        System.out.println("Nome: " + c1.getNome());
        System.out.println("Telefone: " + c1.getTelefone());

        System.out.println("Tentando inserir um telefone curto...");
        c1.setTelefone("123"); 

        System.out.println("Telefone atual no sistema: " + c1.getTelefone());
    }
}