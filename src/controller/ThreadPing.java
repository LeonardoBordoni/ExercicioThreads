package controller;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class ThreadPing extends Thread {

    private final String servidor;
    private final String nome;

    public ThreadPing(String nome, String servidor) {
        this.nome = nome;
        this.servidor = servidor;
    }

    @Override
    public void run() {
        try {
            String os = System.getProperty("os.name").toLowerCase();

            if (!os.contains("linux")) {
                System.out.println("O exercício só roda em Linux.");
                return;
            }

            ProcessBuilder pb = new ProcessBuilder("ping", "-4", "-c", "10", servidor);
            pb.redirectErrorStream(true);
            Process proc = pb.start();

            try (BufferedReader reader = new BufferedReader(new InputStreamReader(proc.getInputStream()))) {
                String line;
                double soma = 0;
                int count = 0;

                while ((line = reader.readLine()) != null) {
                    if (line.contains("time=")) {
                        count++;
                        String tempoStr = line.split("time=")[1].split(" ms")[0];
                        double tempo = Double.parseDouble(tempoStr);
                        soma += tempo;

                        System.out.println(nome + " - Iteração " + count + ": " + tempo + " ms");
                    }
                }

                if (count > 0) {
                    double media = soma / count;
                    System.out.println(nome + " - Tempo médio: " + media + " ms");
                } else {
                    System.out.println(nome + " - Nenhum tempo de resposta capturado.");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
