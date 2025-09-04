package controller;

public class ThreadLinha extends Thread {

	private int[] Vetor = new int[5];
	private int Linha;
	
	public ThreadLinha(int[] Vet, int linha) {
		Vetor = Vet;
		Linha = linha;
	}
	
	
	@Override
	public void run() {
		calc();
	}


	private void calc() {
		int soma = 0;
		for(int i = 0;i < 5; i++) {
			soma = soma + Vetor[i];
		}
		System.out.println("Soma da linha " + Linha + ": " + soma);	
	}
}
