package BiblitecaFuncoes;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class FuncoesGerais {

    /**
     * Limpa a console, imprimindo várias linhas em branco
     * para afastar o conteúdo apresentado anteriormente.
     */
    public static void limparConsole() {
        for (int i = 0; i < 30; i++) {
            System.out.println();
        }
    }

    /**
     *Aguarda que o utilizador pressione a tecla ENTER
     * para continuar a execução do programa.
     */
    public static void esperarEnter() {
        Scanner input = new Scanner(System.in);
        System.out.println("\nPressione ENTER para continuar...");
        input.nextLine();
    }

    /**
     * Imprime o contéudo de um ficheiro
     *
     * @param caminho Caminho do ficheiro a ser lido
     * @throws FileNotFoundException caso o ficheiro não exista
     */
    public static void imprimirFicheiro(String caminho) throws FileNotFoundException {
        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        while (sc.hasNext()) {
            String linha = sc.nextLine();
            System.out.println(linha);
        }
    }


    /**
     * Função que permite escrever num ficheiro o conteudo de uma matriz
     * @param matriz Matriz que se pertende escrever
     * @param caminho Caminho do ficheiro a ser escrito
     * @param separador Separador que se pertende usar para separar os elementos da matriz
     * @throws FileNotFoundException Caso o ficheiro não exista
     */
    public static void escreverMatrizNoFicheiro(String[][]matriz, String caminho, String separador) throws FileNotFoundException {
        File file = new File(caminho);
        PrintWriter pw = new PrintWriter(file);
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                pw.print(matriz[i][j]);
                if (j < matriz[i].length - 1) {
                    pw.print(separador);
                }
            }
            pw.println();
        }
        pw.close();
    }


    /**
     * @param caminho Caminho do ficheiro a ser lido
     * @return Número de linhas de um ficheiro
     * @throws FileNotFoundException caso o ficheiro não exista
     */
    public static int contarNumeroLinhas(String caminho) throws FileNotFoundException {
        File file = new File(caminho);
        Scanner sc = new Scanner(file);

        int contadorLinhas = 0;

        while (sc.hasNextLine()) {
            contadorLinhas++;
            sc.nextLine();
        }
        return contadorLinhas;
    }


    /**
     * Função para contar o número de colunas de um ficheiro
     *
     * @param caminho   Caminho do ficheiro a ser lido
     * @param separador caráter de separação das colunas da primeira linha
     * @return o número de colunas de um ficheiro
     * @throws FileNotFoundException Se o ficheiro não existir
     */
    public static int contarColunasFicheiro(String caminho, String separador) throws FileNotFoundException {
        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        String cabecalhado = sc.nextLine();
        String[] cabecalhoSeparado = cabecalhado.split(separador);

        return cabecalhoSeparado.length;

    }

    /**
     * Função que lê um ficheiro e passa o conteúdo para uma matriz ignorando o cabeçalho
     * @param caminho Caminho do ficheiro a ser lido
     * @param separador caráter de separação das colunas em cada linha
     * @return Retorna uma matriz com todos os dados do ficheiro excepto o cabeçalho
     * @throws FileNotFoundException
     */
    public static String[][] lerFicheiroParaMatrizSemCabecalho(String caminho, String separador) throws FileNotFoundException {

        int numeroLinhasFicheiro = contarNumeroLinhas(caminho);
        int numeroColunasFicheiro = contarColunasFicheiro(caminho, separador);

        String[][] matrizConteudo = new String[numeroLinhasFicheiro - 1][numeroColunasFicheiro];

        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        // Avançar cabeçalho
        sc.nextLine();

        int linhaPreencher = 0;

        while (sc.hasNextLine()) {
            String linhaAtual = sc.nextLine();
            String[] linhaSeparada = linhaAtual.split(separador);

            for (int i = 0; i < linhaSeparada.length; i++) {
                matrizConteudo[linhaPreencher][i] = linhaSeparada[i];
            }

            linhaPreencher++;
        }

        return matrizConteudo;
    }


    /**
     * Função que lê um ficheiro e passa o conteúdo para uma matriz incluindo cabeçalho
     *
     * @param caminho   Caminho do ficheiro a ser lido
     * @param separador caráter de separação das colunas em cada linha
     * @return uma matriz com todos os dados do ficheiro
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static String[][] lerFicheiroParaMatrizComCabecalho(String caminho, String separador) throws FileNotFoundException {

        int numeroLinhasFicheiro = contarNumeroLinhas(caminho);
        int numeroColunasFicheiro = contarColunasFicheiro(caminho, separador);

        String[][] matrizConteudo = new String[numeroLinhasFicheiro][numeroColunasFicheiro];

        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        int linhaPreencher = 0;

        while (sc.hasNextLine()) {
            String linhaAtual = sc.nextLine();
            String[] linhaSeparada = linhaAtual.split(separador);

            for (int i = 0; i < linhaSeparada.length; i++) {
                matrizConteudo[linhaPreencher][i] = linhaSeparada[i];
            }

            linhaPreencher++;
        }

        return matrizConteudo;
    }


    /**
     * Função que imprime uma matriz
     *
     * @param matriz Matriz a ser imprimida
     */
    public static void imprimirMatriz(String[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }


    /**
     * Função DEMONÍACA que recebe uma letra do alfabeto (A a Z) e relaciona com um número até (1 a 26)
     * @param letra Recebe uma letra do alfabeto como parámetro
     * @return Retorna um número inteiro correspondente à letra
     */
    public static int alfabetoParaNumero(String letra) {
        int valor= 0;
        if (letra.equalsIgnoreCase("A")) {
            valor = 1;
        } else if (letra.equalsIgnoreCase("B")) {
            valor = 2;
        } else if (letra.equalsIgnoreCase("C")) {
            valor = 3;
        } else if (letra.equalsIgnoreCase("D")) {
            valor = 4;
        } else if (letra.equalsIgnoreCase("E")) {
            valor = 5;
        } else if (letra.equalsIgnoreCase("F")) {
            valor = 6;
        } else if (letra.equalsIgnoreCase("G")) {
            valor = 7;
        } else if (letra.equalsIgnoreCase("H")) {
            valor = 8;
        } else if (letra.equalsIgnoreCase("I")) {
            valor = 9;
        } else if (letra.equalsIgnoreCase("J")) {
            valor = 10;
        } else if (letra.equalsIgnoreCase("K")) {
            valor = 11;
        } else if (letra.equalsIgnoreCase("L")) {
            valor = 12;
        } else if (letra.equalsIgnoreCase("M")) {
            valor = 13;
        } else if (letra.equalsIgnoreCase("N")) {
            valor = 14;
        } else if (letra.equalsIgnoreCase("O")) {
            valor = 15;
        } else if (letra.equalsIgnoreCase("P")) {
            valor = 16;
        } else if (letra.equalsIgnoreCase("Q")) {
            valor = 17;
        } else if (letra.equalsIgnoreCase("R")) {
            valor = 18;
        } else if (letra.equalsIgnoreCase("S")) {
            valor = 19;
        } else if (letra.equalsIgnoreCase("T")) {
            valor = 20;
        } else if (letra.equalsIgnoreCase("U")) {
            valor = 21;
        } else if (letra.equalsIgnoreCase("V")) {
            valor = 22;
        } else if (letra.equalsIgnoreCase("W")) {
            valor = 23;
        } else if (letra.equalsIgnoreCase("X")) {
            valor = 24;
        } else if (letra.equalsIgnoreCase("Y")) {
            valor = 25;
        } else if (letra.equalsIgnoreCase("Z")) {
            valor = 26;
        }
        return valor;
    }

    /**
     * Funçao para imprimir as letras do alfabeto de A a Z
     *
     * @param numero Um número inteiro que nao seja maior que 26
     */
    public static void imprimirletrasAlfabeto(int numero) {
        String[] alfabeto = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z"};
        //Lançar uma excepçao caso o número seja mais que as letras do alfabeto ?
        System.out.print(alfabeto[numero] + "   ");
    }
}


