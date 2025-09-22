public class Ex004MaximoVetor {
    public static int maximo(int[] v, int n) {
        if (n == 1) {
            return v[0];
        }
        return Math.max(v[n - 1], maximo(v, n - 1));
    }
}