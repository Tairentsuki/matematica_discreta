public class Ex003CopiaInvertida {
    public static void copiar(int[] v1, int[] v2, int indice) {
        if (indice >= v1.length) {
            return;
        }
        v2[indice] = v1[v1.length - 1 - indice];
        copiar(v1, v2, indice + 1);
    }
}