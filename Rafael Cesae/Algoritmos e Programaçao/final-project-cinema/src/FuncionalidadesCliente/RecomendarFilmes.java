package FuncionalidadesCliente;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class RecomendarFilmes {
    public static void recomendarFilme() throws FileNotFoundException {
        Scanner input = new Scanner(System.in);
        int idade, tempoFilme, anoMinimo;
        String generoPreferido;

        System.out.print("Idade: ");
        idade = input.nextInt();

        input.nextLine(); // Limpar o buffer

        System.out.print("Género preferido: ");
        generoPreferido = input.nextLine();

        System.out.print("Tempo disponível (minutos): ");
        tempoFilme = input.nextInt();

        System.out.print("Ano mínimo de lançamento: ");
        anoMinimo = input.nextInt();

        String[] titulos = new String[3];
        String[] generos = new String[3];
        int[] duracoes = new int[3];
        double[] classificacoes = new double[3];
        int[] pontos = new int[3];

        int quantidadeRecomendacoes = 0;

        File ficheiro = new File("GrandeEcra_Ficheiros/GrandeEcra_Filmes.csv");
        Scanner sc = new Scanner(ficheiro);

        sc.nextLine(); // Avançar o cabeçalho

        while (sc.hasNextLine()) {
            String linhaAtual = sc.nextLine();
            String[] elementosLinha = linhaAtual.split(";");


            int idadeMinima = Integer.parseInt(elementosLinha[6]);
            String generoFilme = elementosLinha[2];
            int duracaoFilme = Integer.parseInt(elementosLinha[5]);
            int anoLancamento = Integer.parseInt(elementosLinha[4]);
            double classificacao = Double.parseDouble(elementosLinha[7]);


            if (idade >= idadeMinima) {

                int pontosFilme = 0;

                if (generoFilme.equalsIgnoreCase(generoPreferido)) {
                    pontosFilme += 30;
                }

                if (duracaoFilme <= tempoFilme) {
                    pontosFilme += 20;
                }

                if (anoLancamento >= anoMinimo) {
                    pontosFilme += 10;
                }

                if (classificacao >= 8) {
                    pontosFilme += 20;
                }

                if (classificacao >= 9) {
                    pontosFilme += 10;
                }

                int posicao = 0;

            }
        }
    }
}