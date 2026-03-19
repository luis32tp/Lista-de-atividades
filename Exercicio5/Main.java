package Exercicio5;

 public class Main {
    public static void main(String[] args) {
        Produto p1 = new Produto("Mouse Gamer", 50.00, 120.00, 10);

        p1.exibirStatus();

        p1.vender(4); 
        p1.exibirStatus();
        p1.vender(7);
        p1.exibirStatus();
    }
}
    