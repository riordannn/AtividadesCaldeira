package Exercicio01;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Exercicio01 {

    static Scanner scanner = new Scanner(System.in);

    public static void menu(){
        int num = 1;
        do{
            System.out.println("LISTA DE EXERCICIO 01");
            System.out.println("==========================");
            System.out.println("deseja ver qual atividade? digite o numero conforme o que deseja testar");
            System.out.println(
                    "01-Ler nome" +
                    "02- 2 numeros" +
                    "03- 3 numeros" +
                    "04- salario mínimo" +
                    "05- horário" +
                    "06- idade" +
                    "07- empresa de consorcio" +
                    "08- filas prioritárias"
            );
            num = scanner.nextInt();
            switch(num){
                case 1: exercicio1();
                    break;
                case 2: exercicio2();
                    break;
                case 3: exercicio3();
                    break;
                case 4: exercicio4();
                    break;
                case 5: exercicio5();
                    break;
                case 6: exercicio6();
                    break;
                case 8: exercicio7();
                    break;
                case 7: exercicio8();
                    break;
                default: System.out.println("digitou o numero errado");
            }
        }while (num != 0);
    }

    public static void exercicio1(){
        System.out.println("digite seu nome: ");
        String nome = scanner.next();
        System.out.println(nome);
    }

    public static void exercicio2(){
        System.out.println("digite um numero: ");
        int num1 = scanner.nextInt();
        System.out.println("digite outro numero: ");
        int num2= scanner.nextInt();
        System.out.println("voce digitou primeiro o numero: " + num1 + "e depois o numero:" + num2);
    }

    public static void exercicio3(){

        List<Integer> listaDeNumeros = new ArrayList<Integer>();


    }

    public static void exercicio4(){

    }

    public static void exercicio5(){

    }

    public static void exercicio6(){

    }

    public static void exercicio7(){

    }

    public static void exercicio8(){

    }
        }