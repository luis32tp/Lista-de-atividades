package Exercicio8;

public class Usuario {
    String login;
    String senha;
    int tentativasFalhas = 0;
    boolean bloqueado = false;


    public Usuario(String login, String senha) {
        this.login = login;
        this.senha = senha;
    }

    public boolean autenticar(String senhaInformada) {
        if (this.bloqueado) {
            System.out.println("Usuário '" + this.login + "' está BLOQUEADO.");
            return false;
        }

        if (this.senha.equals(senhaInformada)) {
            this.tentativasFalhas = 0;
            System.out.println("Login realizado com sucesso! " + this.login);
            return true;
        } else {
            this.tentativasFalhas++;
            System.out.println("Senha incorreta!" + this.tentativasFalhas + " de 3.");

            if (this.tentativasFalhas >= 3) {
                this.bloqueado = true;
                System.out.println("Limite atingido! ");
            }
            return false;
        }
    }
}