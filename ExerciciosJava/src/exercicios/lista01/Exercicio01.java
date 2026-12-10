package exercicios.lista01;

import exercicios.Entrada;
import exercicios.ListaBase;

import java.util.Scanner;

public class Exercicio01 extends ListaBase {

    private static final double SALARIO_MINIMO = 1320.00;
    private static final int SEGUNDOS_POR_DIA = 24 * 60 * 60;

    public Exercicio01() {
        adicionar("Ler nome", this::lerNome);
        adicionar("Dois numeros", this::doisNumeros);
        adicionar("Tres numeros", this::tresNumeros);
        adicionar("Salario minimo", this::salarioMinimo);
        adicionar("Horario", this::horario);
        adicionar("Idade", this::idade);
        adicionar("Empresa de consorcio", this::consorcio);
        adicionar("Filas prioritarias", this::filasPrioritarias);
    }

    @Override
    public String getTitulo() {
        return "Lista de exercicios 01";
    }

    private void lerNome(Scanner scanner) {
        System.out.print("digite seu nome: ");
        String nome = Entrada.lerTexto(scanner);
        System.out.println(nome);
    }

    private void doisNumeros(Scanner scanner) {
        System.out.print("digite o primeiro numero: ");
        int numero1 = Entrada.lerInteiro(scanner);
        System.out.print("digite o segundo numero: ");
        int numero2 = Entrada.lerInteiro(scanner);

        System.out.println("primeiro numero: " + numero1);
        System.out.println("segundo numero: " + numero2);
    }

    private void tresNumeros(Scanner scanner) {
        System.out.print("digite o primeiro numero: ");
        int numero1 = Entrada.lerInteiro(scanner);
        System.out.print("digite o segundo numero: ");
        int numero2 = Entrada.lerInteiro(scanner);
        System.out.print("digite o terceiro numero: ");
        int numero3 = Entrada.lerInteiro(scanner);

        int maior = Math.max(numero1, Math.max(numero2, numero3));
        int menor = Math.min(numero1, Math.min(numero2, numero3));
        double media = (numero1 + numero2 + numero3) / 3;

        System.out.println("maior: " + maior);
        System.out.println("menor: " + menor);
        System.out.println("media: " + media);
    }

    private void salarioMinimo(Scanner scanner) {
        System.out.print("digite seu salario: ");
        double salario = Entrada.lerDouble(scanner);

        System.out.println("voce ganha " + (salario / SALARIO_MINIMO) + " salarios minimos");
    }

    private void horario(Scanner scanner) {
        System.out.print("digite as horas: ");
        int horas = Entrada.lerInteiro(scanner);
        System.out.print("digite os minutos: ");
        int minutos = Entrada.lerInteiro(scanner);
        System.out.print("digite os segundos: ");
        int segundos = Entrada.lerInteiro(scanner);

        int passados = horas * 3600 + minutos * 60 + segundos;
        int faltam = SEGUNDOS_POR_DIA - passados;

        System.out.println("horario: " + horas + ":" + minutos + ":" + segundos);
        System.out.println("segundos passados: " + passados);
        System.out.println("segundos que faltam: " + faltam);
    }

    private void idade(Scanner scanner) {
        System.out.print("digite sua idade: ");
        int idade = Entrada.lerInteiro(scanner);

        if (idade < 16) {
            System.out.println("nao pode votar");
        } else if (idade < 18) {
            System.out.println("voto facultativo");
        } else if (idade <= 65) {
            System.out.println("voto obrigatorio");
        } else {
            System.out.println("voto facultativo");
        }
    }

    private void consorcio(Scanner scanner) {
        System.out.print("digite sua idade: ");
        int idade = Entrada.lerInteiro(scanner);
        System.out.print("digite seu salario: ");
        double salario = Entrada.lerDouble(scanner);

        if (idade >= 18 && salario >= 2000.00) {
            System.out.println("pode comprar o automovel");
        } else {
            System.out.println("nao pode comprar o automovel");
        }
    }

    private void filasPrioritarias(Scanner scanner) {
        System.out.println("1 - gestante");
        System.out.println("2 - idosa");
        System.out.println("3 - PCD");
        System.out.println("4 - nenhuma das alternativas");
        System.out.print("escolha uma opcao: ");

        int opcao = Entrada.lerInteiro(scanner);

        if (opcao == 1 || opcao == 2 || opcao == 3) {
            System.out.println("tem direito a fila prioritaria");
        } else if (opcao == 4) {
            System.out.println("nao tem direito a fila prioritaria");
        } else {
            System.out.println("opcao invalida");
        }
    }
}
