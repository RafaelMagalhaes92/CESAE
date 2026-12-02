package FuncionalidadesCliente;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;

import static BiblitecaFuncoes.FuncoesGerais.*;
import static FuncionalidadesCliente.VizualizarMapaSala.visualizarMapa;


public class ReservarBilhetes {
    public static void reservarBilhete() throws FileNotFoundException {
        boolean c = false;
        Scanner input = new Scanner(System.in);

        System.out.println("Selecione uma sala:");
        System.out.println("1- Sala Mar");
        System.out.println("2- Sala Terra");
        System.out.println("3- Sala Sol");
        int opcao = 0;

        while (c == false) {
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


        switch (opcao) {
            case 1:
                quantidadebilhetes("GrandeEcraFicheiros/Sala_Mar.csv");
                break;
            case 2:
                quantidadebilhetes("GrandeEcraFicheiros/Sala_Terra.csv");
                break;
            case 3:
                quantidadebilhetes("GrandeEcraFicheiros/Sala_Sol.csv");
                break;
            default:
                System.out.println("=== Introduza um inteiro de 1 a 3 ===");
        }


    }

    public static void quantidadebilhetes(String caminho) throws FileNotFoundException {
        visualizarMapa(caminho);
        String[][] matriz = lerFicheiroParaMatrizComCabecalho(caminho, ";");
        Scanner input = new Scanner(System.in);
        int lugarOcupado = 0, lugarVazio = 0;
        int quantidadeBilhete;
        String fila= "";
        int lugar;

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                if (matriz[i][j].equals("1")) {
                    lugarOcupado++;
                } else {
                    lugarVazio++;
                }
            }
        }
        do {
            System.out.println("-> Quantidade de bilhetes: ");
            quantidadeBilhete = input.nextInt();
            if(quantidadeBilhete > lugarVazio){
                System.out.println("A quantidade de reserva é superior ao número de lugares disponiveis");
                System.out.println("Introduza um número inteiro entre 1 e " + lugarVazio);
            }
        } while (quantidadeBilhete > lugarVazio);

        for (int i = 0; i < quantidadeBilhete; i--) {
            System.out.println("-> Fila");
            fila = input.next();
            System.out.println("-> Lugar");
            lugar = input.nextInt();
        }

        for (int i = 0; i < matriz.length; i++) {
            alfabetoParaNumero(fila);
            for (int j = 0; j < matriz[0].length; j++) {
                if (matriz[i][j].equals("0")) {
                    matriz[i][j].equals("1");
                    lugarOcupado++;
                } else if (matriz[i][j].equals("1")) {

                }
            }
        }
    }


}

