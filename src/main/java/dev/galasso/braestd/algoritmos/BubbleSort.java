package dev.galasso.braestd.algoritmos;

public class BubbleSort extends Algoritmo {


    public BubbleSort(int[] numeros) {
        super(numeros);
    }

    public BubbleSort(int contagemIteracoes, int[] numeros) {
        super(contagemIteracoes, numeros);
    }

    public int[] ordenar(){
        if (this.numeros == null) {
            return new int[0]; // Evita NullPointerException
        }
        this.numerosOrdenados = this.numeros.clone();
        for (int i = this.numerosOrdenados.length; i > 0 ; i--) {
            for (int j = 0; j < (this.numerosOrdenados.length - 1); j++) {
                if(this.numerosOrdenados[j] > this.numerosOrdenados[j + 1]){
                    this.numerosOrdenados[j] = this.numerosOrdenados[j] + this.numerosOrdenados[j + 1];
                    this.numerosOrdenados[j + 1] = this.numerosOrdenados[j] - this.numerosOrdenados[j + 1];
                    this.numerosOrdenados[j] = this.numerosOrdenados[j] - this.numerosOrdenados[j + 1];
                }
            }
        }

        return this.numerosOrdenados;
    }
}
