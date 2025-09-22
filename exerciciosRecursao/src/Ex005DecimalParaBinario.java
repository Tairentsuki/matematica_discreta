public class Ex005DecimalParaBinario {

    public static String converter(int decimal) {
        if (decimal < 2) {
            return Integer.toString(decimal);
        }
        return converter(decimal / 2) + (decimal % 2);
    }
}