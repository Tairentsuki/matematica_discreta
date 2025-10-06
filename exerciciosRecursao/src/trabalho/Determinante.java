package trabalho;

public class Determinante {

    public static double calcularDeterminante(double[][] matriz) {

        if (matriz.length == 1) {
            return matriz[0][0];
        }

        double determinante = 0;
        int n = matriz.length;

        for (int coluna = 0; coluna < n; coluna++) {
            double[][] submatriz = criarSubmatriz(matriz, 0, coluna);
            double cofator = Math.pow(-1, 0 + coluna) * calcularDeterminante(submatriz);
            determinante += matriz[0][coluna] * cofator;
        }
        return determinante;
    }

    private static double[][] criarSubmatriz(double[][] original, int linhaARemover, int colunaARemover) {
        int n = original.length;
        double[][] novaMatriz = new double[n - 1][n - 1];
        int novaLinha = 0;

        for (int linha = 0; linha < n; linha++) {
            if (linha == linhaARemover) {
                continue;
            }
            int novaColuna = 0;
            for (int coluna = 0; coluna < n; coluna++) {
                if (coluna == colunaARemover) {
                    continue;
                }
                novaMatriz[novaLinha][novaColuna] = original[linha][coluna];
                novaColuna++;
            }
            novaLinha++;
        }
        return novaMatriz;
    }
}