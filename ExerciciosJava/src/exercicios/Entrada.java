package exercicios;

import java.util.Scanner;

public class Entrada {

    public static int lerInteiro(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("digite um numero: ");
        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }

    public static double lerDouble(Scanner scanner) {
        while (!scanner.hasNextDouble()) {
            scanner.next();
            System.out.print("digite um numero: ");
        }
        double valor = scanner.nextDouble();
        scanner.nextLine();
        return valor;
    }

    public static String lerTexto(Scanner scanner) {
        return scanner.nextLine();
    }
}
