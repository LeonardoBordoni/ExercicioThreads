package controller;

public class ThreadVetor extends Thread {

    private int num;
    private int[] vetor;

    public ThreadVetor(int num, int[] vetor) {
        this.num = num;
        this.vetor = vetor;
    }

    @Override
    public void run() {
        long inicio = System.nanoTime();

        if (num % 2 == 0) {
            for (int i = 0; i < vetor.length; i++) {
                int x = vetor[i];
            }
        } else {
            for (int v : vetor) {
                int x = v;
            }
        }

        long fim = System.nanoTime();
        double tempoSeg = (fim - inicio) / 1_000_000_000.0;

        System.out.println("Thread " + num + " terminou em " + tempoSeg + "s");
    }
}
