package Exercicio8;

public class Main {
    public static void main(String[] args) {
        Usuario user = new Usuario("luis.molon", "java123");

        user.autenticar("senha_errada_1");
        user.autenticar("senha_errada_2");
        user.autenticar("senha_errada_3");

        System.out.println("-----------------------------------");

        System.out.println("Tentando logar com a senha certa após o bloqueio...");
        user.autenticar("java123"); 
    }
}