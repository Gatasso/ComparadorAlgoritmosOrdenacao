package dev.galasso.braestd.algoritmos;

public class SelectionSort extends Algoritmo{
    public SelectionSort(int[] numeros) {
        super(numeros);
    }

    public SelectionSort(int contagemIteracoes, int[] numeros) {
        super(contagemIteracoes, numeros);
    }

    @Override
    public int[] ordenar() {
        if (this.numeros == null) {
            return new int[0]; // Evita NullPointerException
        }
        this.numerosOrdenados = this.numeros.clone();
        for (int i = 0; i < (this.numerosOrdenados.length - 1); i++) {
            int indexMenor = i;
            for (int j = (i + 1); j < this.numerosOrdenados.length; j++) {
                if (this.numerosOrdenados[j] < this.numerosOrdenados[indexMenor]) {
                    indexMenor = j;
                }
            }
            if (indexMenor != i) {
                this.numerosOrdenados[i] += this.numerosOrdenados[indexMenor];
                this.numerosOrdenados[indexMenor] = (this.numerosOrdenados[i] - this.numerosOrdenados[indexMenor]);
                this.numerosOrdenados[i] -= this.numerosOrdenados[indexMenor];
            }
        }
        return this.numerosOrdenados;
    }
}
