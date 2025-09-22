public class Main {

    // Função auxiliar para imprimir vetores sem usar "java.util.Arrays"
    public static void imprimirVetor(String nomeDoVetor, int[] vetor) {
        System.out.print(nomeDoVetor + ": [");
        for (int i = 0; i < vetor.length; i++) {
            System.out.print(vetor[i]);
            if (i < vetor.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    public static void main(String[] args) {

        System.out.println("--- Exercicio 1: Produto dos Elementos de um Vetor ---");
        int[] vetor1 = {1, 2, 3, 4, 5};
        long resultado1 = Ex001ProdutoVetor.produto(vetor1, 0);
        imprimirVetor("Vetor", vetor1);
        System.out.println("Produto: " + resultado1);
        System.out.println("----------------------------------------------------\n");

        System.out.println("--- Exercicio 2: Funcao Potencia ---");
        double base2 = 2;
        int expoente2 = 10;
        double resultado2 = Ex002Potencia.potencia(base2, expoente2);
        System.out.println(base2 + " elevado a " + expoente2 + " = " + resultado2);
        System.out.println("----------------------------------------------------\n");

        System.out.println("--- Exercicio 3: Copiar Vetor de Modo Invertido ---");
        int[] vetor3_origem = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
        int[] vetor3_destino = new int[vetor3_origem.length];
        Ex003CopiaInvertida.copiar(vetor3_origem, vetor3_destino, 0);
        imprimirVetor("Vetor Original", vetor3_origem);
        imprimirVetor("Vetor Destino (Invertido)", vetor3_destino);
        System.out.println("----------------------------------------------------\n");

        System.out.println("--- Exercicio 4: Maior Elemento de um Vetor ---");
        int[] vetor4 = {6, 2, 90, 34, 1, 17, 105, 25, 31, 19};
        int resultado4 = Ex004MaximoVetor.maximo(vetor4, vetor4.length);
        imprimirVetor("Vetor", vetor4);
        System.out.println("Maior Elemento: " + resultado4);
        System.out.println("----------------------------------------------------\n");

        System.out.println("--- Exercicio 5: Converter Decimal para Binario ---");
        int numero5 = 156;
        String resultado5 = Ex005DecimalParaBinario.converter(numero5);
        System.out.println("O numero " + numero5 + " em binario e: " + resultado5);
        System.out.println("----------------------------------------------------\n");
    }
}