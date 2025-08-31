package controller;

import quicksort.matheus.QuickSort_Ex04Controller;

public class ExerciciosQuickSort_Ex05Controller {

	public int[] Ordenacao(int[] vetor) {
		QuickSort_Ex04Controller m = new QuickSort_Ex04Controller();
		vetor = m.QuickSort(vetor, 0, vetor.length - 1);
		return vetor;
	}

}
