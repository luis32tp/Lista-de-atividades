package Exercicio9;

import java.util.Random;

public class Dado {
    private Random gerador = new Random();

    public int rolar() {
        return gerador.nextInt(6) + 1;
    }
}