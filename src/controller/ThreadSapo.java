package controller;

import java.util.concurrent.atomic.AtomicInteger;

public class ThreadSapo extends Thread {

    private static AtomicInteger colocacao = new AtomicInteger(1);

    private String nome;
    private int distanciaMax;
    private int saltoMax;

    public ThreadSapo(String nome, int distanciaMax, int saltoMax) {
        this.nome = nome;
        this.distanciaMax = distanciaMax;
        this.saltoMax = saltoMax;
    }

    @Override
    public void run() {
        int percorrido = 0;

        while (percorrido < distanciaMax) {
            int salto = (int) (Math.random() * (saltoMax + 1));
            percorrido += salto;

            if (percorrido > distanciaMax) {
                percorrido = distanciaMax;
            }

            System.out.println(nome + " saltou " + salto + "m (Total: " + percorrido + "m)");

            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        int lugar = colocacao.getAndIncrement();
        System.out.println(nome + " chegou em " + lugar + "* lugar!");
    }
}
