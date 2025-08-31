package view;

import controller.ExerciciosQuickSort_Ex05Controller;

public class ExerciciosQuickSort_Ex05View {
	
	
	public ExerciciosQuickSort_Ex05View() {
		super();
	}

	public static void main(String[] args) {
		
		ExerciciosQuickSort_Ex05Controller m = new ExerciciosQuickSort_Ex05Controller();
		
		int[] vetor1 = {74, 20, 74, 87, 81, 16, 25, 99, 44, 58};
		int[] vetor2 = {44, 43, 42, 41, 40, 39, 38};
		int[] vetor3 = {31, 32, 33, 34, 99, 98, 97, 96};
		
		vetor1 = m.Ordenacao(vetor1);
		vetor2 = m.Ordenacao(vetor2);
		vetor3 = m.Ordenacao(vetor3);
		
		for (int valor: vetor1) {
			System.out.print(valor);
			System.out.print(" ");
		}
		System.out.println();

		for (int valor: vetor2) {
			System.out.print(valor);
			System.out.print(" ");
		}
		System.out.println();
		
		for (int valor: vetor3) {
			System.out.print(valor);
			System.out.print(" ");
		}
		
	}

}
