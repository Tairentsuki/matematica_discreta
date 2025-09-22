public class Ex001ProdutoVetor {
    public static long produto(int[] v, int indice) {
        if (indice >= v.length) {
            return 1;
        }
        return v[indice] * produto(v, indice + 1);
    }
}