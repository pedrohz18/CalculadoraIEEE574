import java.util.Scanner;

public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.println("--- Calculadora IEEE 754 ---");

    System.out.print("Digite o primeiro número decimal: ");
    float num1 = scanner.nextFloat();

    System.out.print("Digite o segundo número decimal: ");
    float num2 = scanner.nextFloat();

    // Conversão dos números de entrada
    String[] bin1 = CalculadoraIEEE754.floatParaBits(num1);
    String[] bin2 = CalculadoraIEEE754.floatParaBits(num2);

    System.out.println("\nRepresentação IEEE 754 de " + num1 + ":");
    System.out.println("Sinal: " + bin1[0] + " | Expoente: " + bin1[1] + " | Mantissa: " + bin1[2]);

    System.out.println("\nRepresentação IEEE 754 de " + num2 + ":");
    System.out.println("Sinal: " + bin2[0] + " | Expoente: " + bin2[1] + " | Mantissa: " + bin2[2]);

    // Operação normal da linguagem
    float somaNormal = num1 + num2;
    String[] binSoma = CalculadoraIEEE754.floatParaBits(somaNormal);

    System.out.println("\nResultado da soma (" + num1 + " + " + num2 + "): " + somaNormal);
    System.out.println("Representação IEEE 754 do resultado da soma:");
    System.out.println("Sinal: " + binSoma[0] + " | Expoente: " + binSoma[1] + " | Mantissa: " + binSoma[2]);

    scanner.close();
}