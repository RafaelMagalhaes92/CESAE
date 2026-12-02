package FuncionalidadesCliente;

import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;

import static BiblitecaFuncoes.FuncoesGerais.*;
import static FuncionalidadesCliente.VizualizarMapaSala.visualizarMapa;


public class ReservarBilhetes {

    /**
     * Função que mostra o menu de escolha da Sala que se pretende reservar bilhetes
     * @throws FileNotFoundException Caso ficheiro não exista
     */
    public static void salaParaReservarBilhete() throws FileNotFoundException {
        boolean c = false;
        Scanner input = new Scanner(System.in);

        System.out.println("Selecione uma sala:");
        System.out.println("1- Sala Mar");
        System.out.println("2- Sala Terra");
        System.out.println("3- Sala Sol");
        int opcao = 0;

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

        switch (opcao) {
            case 1:
                quantidadebilhetes("GrandeEcraFicheiros/Sala_Mar.csv", "Mar");
                break;
            case 2:
                quantidadebilhetes("GrandeEcraFicheiros/Sala_Terra.csv", "Terra");
                break;
            case 3:
                quantidadebilhetes("GrandeEcraFicheiros/Sala_Sol.csv", "Sol");
                break;
            default:
                System.out.println("=== Introduza um inteiro de 1 a 3 ===");
        }


    }

    /**
     * Função que permite escolher a quantidade de bilhetes e fazer a reserva dos mesmos
     * @param caminho Caminho do ficheiro da sala de cinema
     * @param sala Nome da sala de cinema
     * @throws FileNotFoundException Caso o ficheiro não exista
     */
    public static void quantidadebilhetes(String caminho, String sala) throws FileNotFoundException {

        visualizarMapa(caminho);
        String[][] matriz = lerFicheiroParaMatrizComCabecalho(caminho, ";");
        Scanner input = new Scanner(System.in);

        int lugarOcupado = 0;
        int lugarVazio = 0;

        int quantidadeBilhete;
        String fila;
        int lugar;

        boolean validado = false;


        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j].equals("1")) {
                    lugarOcupado++;
                } else {
                    lugarVazio++;
                }
            }
        }

        do {
            System.out.print("-> Quantidade de bilhetes: ");
            quantidadeBilhete = input.nextInt();
            if (quantidadeBilhete < 1 || quantidadeBilhete > lugarVazio) {
                System.out.println("Número de lugares disponíveis é inferior a quantidade de reserva inserida");
                System.out.println("Introduza um número entre 1 e " + lugarVazio);
            } else {
                validado = true;
            }
        } while (!validado);


        for (int b = 0; b < quantidadeBilhete; b++) {
            boolean lugarReservado = false;
            while (!lugarReservado) {
                System.out.println("-> Fila: ");
                fila = input.next().toUpperCase();
                int numeroFila = alfabetoParaNumero(fila) - 1;

                if (numeroFila < 0 || numeroFila >= matriz.length) {
                    System.out.println("Fila inválida!");
                } else {
                    System.out.println("-> Lugar: ");
                    lugar = input.nextInt();
                    if (lugar < 1 || lugar > matriz[numeroFila].length) {
                        System.out.println("Lugar inválido!");
                    } else if (matriz[numeroFila][lugar - 1].equals("0")) {
                        matriz[numeroFila][lugar - 1] = "1";
                        lugarOcupado++;
                        lugarVazio--;
                        lugarReservado = true;
                    } else {
                        System.out.println("Este lugar já se encontra ocupado!");
                        System.out.println("Por favor, escolha outro lugar.");

                    }
                }
            }
        }
        escreverMatrizNoFicheiro(matriz,caminho,";");

        System.out.println("\nReserva concluída!");
        System.out.println("======================================");
        System.out.println("Sala                               : " + sala);
        System.out.println("Bilhetes reservados                : " + quantidadeBilhete);
        System.out.println("--------------------------------------");

        esperarEnter();
        limparConsole();
    }
}


