package exercicios;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;

public abstract class ListaBase implements ListaDeExercicios {

    private final List<Exercicio> exercicios = new ArrayList<>();

    private static class Exercicio {
        String titulo;
        Consumer<Scanner> acao;

        Exercicio(String titulo, Consumer<Scanner> acao) {
            this.titulo = titulo;
            this.acao = acao;
        }
    }

    protected void adicionar(String titulo, Consumer<Scanner> acao) {
        exercicios.add(new Exercicio(titulo, acao));
    }

    @Override
    public void menu(Scanner scanner) {
        int opcao;

        do {
            System.out.println();
            System.out.println(getTitulo());
            System.out.println("--------------------");
            for (int i = 0; i < exercicios.size(); i++) {
                System.out.println((i + 1) + " - " + exercicios.get(i).titulo);
            }
            System.out.println("0 - voltar");
            System.out.print("escolha um exercicio: ");
            opcao = Entrada.lerInteiro(scanner);
            System.out.println();

            if (opcao == 0) {
                break;
            }
            if (opcao < 1 || opcao > exercicios.size()) {
                System.out.println("opcao invalida");
                continue;
            }

            exercicios.get(opcao - 1).acao.accept(scanner);
        } while (true);
    }
}
