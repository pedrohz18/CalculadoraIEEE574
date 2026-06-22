import java.util.Scanner;

public class CalculadoraIEEE754 {

    // Conversão manual do número decimal para as partes da máquina IEEE 754
    public static String[] floatParaBits(float n) {
        String[] bits = new String[3];

        // Bit de sinal
        bits[0] = (n < 0) ? "1" : "0";
        n = Math.abs(n);

        // Caso Para o número zero
        if (n == 0.0f) {
            bits[1] = "00000000";
            bits[2] = "00000000000000000000000";
            return bits;
        }

        // Separa a parte inteira da Fracionária
        int intPart = (int) n;
        float fracPart = n - intPart;

        // Converte a parte inteira para binário
        String intBin = "";
        if (intPart > 0) {
            intBin = Integer.toBinaryString(intPart);
        }

        // Converte a parte fracionária para binário (limite de 30 bits)
        StringBuilder fracBin = new StringBuilder();
        while (fracPart > 0 && fracBin.length() < 30) {
            fracPart *= 2;
            int bit = (int) fracPart;
            fracBin.append(bit);
            fracPart -= bit;
        }

        // Normalização
        int exponentReal = 0;
        String mantissa = "";

        if (intPart > 0) {
            // Normalizar movendo a virgula
            String fullBin = intBin + fracBin.toString();
            exponentReal = intBin.length() - 1;
            mantissa = fullBin.substring(1); // Remove o bit oculto (primeiro 1)
        } else {
            String fBin = fracBin.toString();
            int firstOne = fBin.indexOf('1');

            if (firstOne == -1) {
                bits[1] = "00000000";
                bits[2] = "00000000000000000000000";
                return bits;
            }
            exponentReal = -(firstOne + 1);
            mantissa = fBin.substring(firstOne + 1);
        }

        //Calcula o expoente viés de 127
        int exponentBiased = exponentReal + 127;
        String exponentBin = Integer.toBinaryString(exponentBiased);

        // Preenche com zeros à esquerda até garantir 8 bits
        while (exponentBin.length() < 8) {
            exponentBin = "0" + exponentBin;
        }
        bits[1] = exponentBin;

        // 7. Ajusta a mantissa para ter exatamente 23 bits.
        StringBuilder mantissaBuilder = new StringBuilder(mantissa);
        while (mantissaBuilder.length() < 23) {
            mantissaBuilder.append("0");
        }
        // Garante que não ultrapasse 23 bits
        bits[2] = mantissaBuilder.substring(0, 23);

        return bits;
    }

}