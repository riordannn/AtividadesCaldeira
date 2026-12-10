import exercicios.Entrada;
import exercicios.ListaDeExercicios;

import java.io.File;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<ListaDeExercicios> listas = buscarListas();

        int opcao;
        do {
            System.out.println();
            System.out.println("LISTAS DE EXERCICIOS");
            System.out.println("--------------------");
            for (int i = 0; i < listas.size(); i++) {
                System.out.println((i + 1) + " - " + listas.get(i).getTitulo());
            }
            System.out.println("0 - sair");
            System.out.print("escolha uma lista: ");
            opcao = Entrada.lerInteiro(scanner);

            if (opcao > 0 && opcao <= listas.size()) {
                listas.get(opcao - 1).menu(scanner);
            } else if (opcao != 0) {
                System.out.println("opcao invalida");
            }
        } while (opcao != 0);

        scanner.close();
    }

    public static List<ListaDeExercicios> buscarListas() {
        List<ListaDeExercicios> listas = new ArrayList<>();

        try {
            URL url = Main.class.getClassLoader().getResource("exercicios");
            if (url == null) {
                return listas;
            }

            procurarListas(new File(url.toURI()), "exercicios", listas);
        } catch (Exception e) {
            System.out.println("erro ao carregar as listas: " + e.getMessage());
        }

        return listas;
    }

    private static void procurarListas(File pasta, String pacote, List<ListaDeExercicios> listas) throws Exception {
        File[] arquivos = pasta.listFiles();
        if (arquivos == null) {
            return;
        }

        Arrays.sort(arquivos);
        for (File arquivo : arquivos) {
            if (arquivo.isDirectory()) {
                procurarListas(arquivo, pacote + "." + arquivo.getName(), listas);
                continue;
            }

            if (pacote.equals("exercicios")) {
                continue;
            }

            String nome = arquivo.getName();
            if (!nome.endsWith(".class") || nome.contains("$")) {
                continue;
            }

            String nomeClasse = pacote + "." + nome.substring(0, nome.length() - 6);
            Class<?> classe = Class.forName(nomeClasse);
            if (ListaDeExercicios.class.isAssignableFrom(classe)
                    && !classe.isInterface()
                    && !Modifier.isAbstract(classe.getModifiers())) {
                listas.add((ListaDeExercicios) classe.getDeclaredConstructor().newInstance());
            }
        }
    }
}
