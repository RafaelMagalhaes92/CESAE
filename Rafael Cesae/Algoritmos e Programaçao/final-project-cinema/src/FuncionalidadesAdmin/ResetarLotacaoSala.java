package FuncionalidadesAdmin;

import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;

import static BiblitecaFuncoes.FuncoesGerais.*;

public class ResetarLotacaoSala {

    /**
     * Funçao para o admin escolher a sala que pertende resetar a lotação
     * @throws FileNotFoundException Caso o ficheiro não exista
     */
    public static void adminEscolherSala() throws FileNotFoundException {
        Scanner input = new Scanner(System.in);
        boolean c = false;
        boolean confirmacaoValida = false;
        int opcao = 0;
        String confirmacao= "";


        System.out.println("=====================================================");
        System.out.println("          || REPOR LOTAÇÃO DA SALA ||");
        System.out.println("=====================================================");
        System.out.println("Selecione uma sala:");
        System.out.println("1- Sala Mar");
        System.out.println("2- Sala Terra");
        System.out.println("3- Sala Sol");

        while (!c) {
            try {
                opcao = input.nextInt();
                if (opcao >= 1 && opcao <= 3) {
                    c = true;
                } else {
                    System.out.println("Introduza um número inteiro entre 1 e 3.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Introduza um número inteiro entre 1 e 3.");
            }
        }
        input.nextLine();

        while (!confirmacaoValida) {
            System.out.println("-> Confirma a reposição da lotação da Sala ? (S/N):");
            confirmacao = input.nextLine();
            if (confirmacao.equalsIgnoreCase("S") || confirmacao.equalsIgnoreCase("N")){
                confirmacaoValida= true;
            } else {
                System.out.println("================================================================");
                System.out.println("ERRO : Introduza apenas 'S' para confirmar ou 'N' para cancelar.");
                System.out.println("================================================================");
            }
        }

        if(confirmacao.equalsIgnoreCase("S")) {

            switch (opcao) {
                case 1:
                    resetarLotacaoSala("GrandeEcraFicheiros/Sala_Mar.csv", "Mar");
                    break;
                case 2:
                    resetarLotacaoSala("GrandeEcraFicheiros/Sala_Terra.csv", "Terra");
                    break;
                case 3:
                    resetarLotacaoSala("GrandeEcraFicheiros/Sala_Sol.csv", "Sol");
                    break;
                default:
                    System.out.println("=== Introduza um inteiro de 1 a 3 ===");
            }
        }else if (confirmacao.equalsIgnoreCase("N")) {
            System.out.println(" -- Operação Interrompida. Nenhum lugar foi alterado. --");
        }
    }

    /**
     * Função de resetar a lotação de uma sala
     * @param caminho Caminho para o ficheiro da sala
     * @param sala Nome da Sala
     * @throws FileNotFoundException Caso o ficheiro não exista
     */
    public static void resetarLotacaoSala(String caminho, String sala) throws FileNotFoundException {
        int lugarOcupado = 0, lugarVazio = 0;
        int totalLugares;

        String[][] matriz = lerFicheiroParaMatrizComCabecalho(caminho, ";");

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                if (matriz[i][j].equals("1")) {
                    matriz[i][j] = "0";
                    lugarOcupado++;
                } else {
                    lugarVazio++;
                }
            }
        }
        totalLugares = lugarVazio + lugarOcupado;

        escreverMatrizNoFicheiro(matriz, caminho, ";");
        System.out.println("\n--------------------------------------------");
        System.out.println("Lotação resposta com sucesso.");
        System.out.println("Sala                         : " + sala);
        System.out.println("Lugares libertados           : " + lugarOcupado);
        System.out.println("Lugares disponíveis          : " + totalLugares + " de " + totalLugares);
        System.out.println("--------------------------------------------");

        esperarEnter();
        limparConsole();
    }
}