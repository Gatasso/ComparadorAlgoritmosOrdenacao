package dev.galasso.braestd.algoritmos;

abstract public  class Algoritmo {
    int numeros[], numerosOrdenados[];
    int contagemIteracoes;

    public Algoritmo(int[] numeros) {
        this.numeros = numeros;
        this.numerosOrdenados = numeros;
    }
    public Algoritmo(int contagemIteracoes, int[] numeros) {
        this.numeros = numeros;
        this.numerosOrdenados = numeros;
    }

    abstract public int[] ordenar();
    public void imprimirListaOrdenada(){
        ordenar();
        for (int i = 0; i < this.numerosOrdenados.length; i++) {
            System.out.print(numerosOrdenados[i]);
            if (i != (this.numerosOrdenados.length - 1)) {
                System.out.print("-");
            }
        }
    }
}
