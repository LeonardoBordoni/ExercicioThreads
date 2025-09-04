package view;

import controller.ThreadPing;

public class Exercicio5 {

    public static void main(String[] args) {
        ThreadPing uol = new ThreadPing("UOL", "www.uol.com.br");
        ThreadPing terra = new ThreadPing("Terra", "www.terra.com.br");
        ThreadPing google = new ThreadPing("Google", "www.google.com.br");

        uol.start();
        terra.start();
        google.start();
    }
}
