package dev.galasso.braestd;

import dev.galasso.braestd.algoritmos.BubbleSort;
import dev.galasso.braestd.algoritmos.SelectionSort;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int vetor[] = {9, 3, 7, 5, 2, 10, 4, 6};
        BubbleSort bubble = new BubbleSort(vetor);
        SelectionSort selection = new SelectionSort(vetor);

        //bubble.ordenar();
        //bubble.imprimirListaOrdenada();
        selection.ordenar();
        selection.imprimirListaOrdenada();
    }
}