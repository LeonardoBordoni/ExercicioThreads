package view;

import controller.ThreadLinha;

public class Exercicio2 {

	public static void main(String[] args) {
		int[][] Matriz = new int[3][5];	
		

		
		for(int i = 0; i < 3; i++) {
			for(int j = 0; j < 5; j++) {
				Matriz[i][j] = (int) (Math.random() * 1000);
			}
		}
		
		for(int i = 0; i < 3; i++) {
			int[] VetorLinha = new int[5];
			
			for(int j = 0; j < 5; j++) {
				VetorLinha[j] = Matriz[i][j];
			}
			int Linha = (i + 1);
			ThreadLinha t = new ThreadLinha(VetorLinha, Linha);
			t.start();
		}

	}

}
