package exercicios.lista02;

import exercicios.Entrada;
import exercicios.ListaBase;

import java.util.Scanner;

public class Exercicio02 extends ListaBase {

    private static final int INIMIGOS = 300000;

    public Exercicio02() {
        adicionar("Numeros primos", this::primos);
        adicionar("Calculadora", this::calculadora);
        adicionar("Metade da string", this::metadeString);
        adicionar("String ao contrario", this::stringAoContrario);
        adicionar("Jogo de adivinhacao", this::adivinhacao);
    }

    @Override
    public String getTitulo() {
        return "Lista de exercicios 02";
    }

    private void primos(Scanner scanner) {
        System.out.print("digite o primeiro numero do intervalo: ");
        int inicio = Entrada.lerInteiro(scanner);
        System.out.print("digite o segundo numero do intervalo: ");
        int fim = Entrada.lerInteiro(scanner);

        if (inicio > fim) {
            int aux = inicio;
            inicio = fim;
            fim = aux;
        }

        System.out.println("primos entre " + inicio + " e " + fim + ":");

        for (int numero = inicio; numero <= fim; numero++) {
            boolean primo = true;

            for (int i = 2; i <= Math.sqrt(numero); i++) {
                if (numero % i == 0) {
                    primo = false;
                    break;
                }
            }

            if (primo) {
                System.out.println(numero);
            }
        }
    }

    private void calculadora(Scanner scanner) {
        String continuar = "s";

        while (continuar.equalsIgnoreCase("s")) {
            System.out.print("digite o primeiro numero: ");
            double numero1 = Entrada.lerDouble(scanner);
            System.out.print("digite o segundo numero: ");
            double numero2 = Entrada.lerDouble(scanner);

            System.out.println("1 - somar");
            System.out.println("2 - subtrair");
            System.out.println("3 - multiplicar");
            System.out.println("4 - dividir");
            System.out.print("escolha a operacao: ");
            int operacao = Entrada.lerInteiro(scanner);

            if (operacao == 1) {
                System.out.println("resultado: " + (numero1 + numero2));
            } else if (operacao == 2) {
                System.out.println("resultado: " + (numero1 - numero2));
            } else if (operacao == 3) {
                System.out.println("resultado: " + (numero1 * numero2));
            } else if (operacao == 4) {
                if (numero2 == 0) {
                    System.out.println("nao da para dividir por zero");
                } else {
                    System.out.println("resultado: " + (numero1 / numero2));
                }
            } else {
                System.out.println("operacao invalida");
            }

            System.out.print("deseja continuar? (s/n): ");
            continuar = Entrada.lerTexto(scanner);
        }
    }

    private void metadeString(Scanner scanner) {
        System.out.print("digite uma string: ");
        String texto = Entrada.lerTexto(scanner);

        int metade = texto.length() / 2;
        System.out.println(texto.substring(0, metade));
    }

    private void stringAoContrario(Scanner scanner) {
        System.out.print("digite uma string: ");
        String texto = Entrada.lerTexto(scanner);

        String invertida = "";
        for (int i = texto.length() - 1; i >= 0; i--) {
            invertida = invertida + texto.charAt(i);
        }

        System.out.println(invertida);
    }

    private void adivinhacao(Scanner scanner) {
        System.out.println("Leonidas quer saber quantos inimigos os 300 espartanos vao enfrentar.");

        int palpite = 0;
        while (palpite != INIMIGOS) {
            System.out.print("digite seu palpite: ");
            palpite = Entrada.lerInteiro(scanner);

            if (palpite < INIMIGOS) {
                System.out.println("Um pouco mais!");
            } else if (palpite > INIMIGOS) {
                System.out.println("Um pouco menos!");
            }
        }

        System.out.println("Acertou! Eram " + INIMIGOS + " inimigos.");
    }
}
