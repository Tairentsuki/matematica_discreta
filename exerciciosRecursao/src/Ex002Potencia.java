public class Ex002Potencia {
    public static double potencia(double base, int expoente) {
        if (expoente == 0) {
            return 1;
        }
        if (expoente == 1) {
            return base;
        }
        return base * potencia(base, expoente - 1);
    }
}