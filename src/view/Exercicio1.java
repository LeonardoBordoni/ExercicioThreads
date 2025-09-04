package view;

import controller.ThreadId;

public class Exercicio1 {

	public static void main(String[] args) {
		
		for(int i = 0; i < 5; i++) {
			ThreadId t = new ThreadId();
			t.start();
		}

	}

}
