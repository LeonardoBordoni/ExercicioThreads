package view;

import controller.ThreadSapo;

public class Exercicio4 {

    public static void main(String[] args) {
        int distanciaMax = 50;
        int saltoMax = 5;

        for (int i = 1; i <= 5; i++) {
            ThreadSapo sapo = new ThreadSapo("Sapo " + i, distanciaMax, saltoMax);
            sapo.start();
        }
    }
}
