import Exercicio01.Exercicio01;
import java.util.Scanner;

public class Main {

    public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);
        int num = 1;
        do{
            System.out.println("BEM VINDO A LISTA DE LISTAS DE EXERCICIOS");
            System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++");
            System.out.println("deseja ver qual atividade? digite o numero conforme o que deseja testar");
            System.out.println(
                    "01- Lista de exercicios 01" +
                            "02- 2 numeros" +
                            "03- 3 numeros" +
                            "04- salario mínimo" +
                            "05- horário" +
                            "06- idade" +
                            "07- empresa de consorcio" +
                            "08- filas prioritárias"
            );
            System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++");
            num = scanner.nextInt();
            switch(num){
                case 1: Exercicio01.menu();
                    break;
                case 2:
                    break;
                case 3: ;
                    break;
                case 4: ;
                    break;
                case 5: ;
                    break;
                case 6: ;
                    break;
                case 8: ;
                    break;
                case 7:  ;
                    break;
                default: System.out.println("digitou o numero errado");
            }
        }while (num != 0);
        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++");
    }
}
