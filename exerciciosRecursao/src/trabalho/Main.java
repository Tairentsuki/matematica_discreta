package trabalho;

public class Main{
    public static void main(String[] args) {

        double[][] matriz4x4 = {
                {4, 5, -3},
                {2, 1, 0},
                {3, -1, 1}
        };

        double det = Determinante.calcularDeterminante(matriz4x4);
        System.out.println("O determinante da matriz é: " + det);
    }
}