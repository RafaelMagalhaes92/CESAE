package BiblitecaFuncoes;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class FuncoesGerais {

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

    public static void escreverFicheiro(String caminho) throws FileNotFoundException {
        File file = new File(caminho);
        PrintWriter printWriter = new PrintWriter(file);
        String conteudo;


        Scanner input = new Scanner(System.in);
        System.out.println("Introduza o conteudo do seu ficheiro.");
        conteudo = input.nextLine(); // Pede ao utilizador para escrever no ficheiro

        printWriter.println(conteudo); //Escreve no ficheiro o conteudo
        printWriter.close();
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


    public static void criarFicheiro(String caminho) throws FileNotFoundException {
        File file = new File(caminho);
        PrintWriter printWriter = new PrintWriter(file);

        printWriter.println();

    }

    public static void copiarFicheiro(String caminhoOriginal, String caminhoCopia) throws FileNotFoundException {
        File ficheiroOriginal = new File(caminhoOriginal);
        Scanner sc = new Scanner((ficheiroOriginal));

        File ficheiroCopia = new File(caminhoCopia);
        PrintWriter printWriter = new PrintWriter(ficheiroCopia);

        while (sc.hasNextLine()) {
            String linhaAtual = sc.nextLine();
            printWriter.println(linhaAtual);
        }
        printWriter.close();
    }

    public static int somaNumerosFicheiro(String caminho) throws FileNotFoundException {
        File file = new File(caminho);
        Scanner sc = new Scanner(file);

        int total = 0;

        while (sc.hasNextInt()) {
            int numero = sc.nextInt();
            total += numero;
        }
        return total;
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

    public static int contarNumeroPalavras(String caminho) throws FileNotFoundException {
        File file = new File(caminho);
        Scanner sc = new Scanner(file);

        int contadorPalavras = 0;

        while (sc.hasNextLine()) {
            contadorPalavras++;
            sc.next();
        }
        return contadorPalavras;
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
     * Função que recebe uma letra do alfabeto (A a Z) e relaciona com um número até (1 a 26)
     * @param letra Letra do alfabeto a receber
     */
    public static void alfabetoParaNumero(String letra) {
        int valor;
        if (letra.equalsIgnoreCase("A")) {
            valor = 1;
            System.out.print(valor);
        } else if (letra.equalsIgnoreCase("B")) {
            valor = 2;
            System.out.print(valor);
        } else if (letra.equalsIgnoreCase("C")) {
            valor = 3;
            System.out.print(valor);
        } else if (letra.equalsIgnoreCase("D")) {
            valor = 4;
            System.out.print(valor);
        } else if (letra.equalsIgnoreCase("E")) {
            valor = 5;
            System.out.print(valor);
        } else if (letra.equalsIgnoreCase("F")) {
            valor = 6;
            System.out.print(valor);
        } else if (letra.equalsIgnoreCase("G")) {
            valor = 7;
            System.out.print(valor);
        } else if (letra.equalsIgnoreCase("H")) {
            valor = 8;
            System.out.print(valor);
        } else if (letra.equalsIgnoreCase("I")) {
            valor = 9;
            System.out.print(valor);
        } else if (letra.equalsIgnoreCase("J")) {
            valor = 10;
            System.out.print(valor);
        } else if (letra.equalsIgnoreCase("K")) {
            valor = 11;
            System.out.print(valor);
        } else if (letra.equalsIgnoreCase("L")) {
            valor = 12;
            System.out.print(valor);
        } else if (letra.equalsIgnoreCase("M")) {
            valor = 13;
            System.out.print(valor);
        } else if (letra.equalsIgnoreCase("N")) {
            valor = 14;
            System.out.print(valor);
        } else if (letra.equalsIgnoreCase("O")) {
            valor = 15;
            System.out.print(valor);
        } else if (letra.equalsIgnoreCase("P")) {
            valor = 16;
            System.out.print(valor);
        } else if (letra.equalsIgnoreCase("Q")) {
            valor = 17;
            System.out.print(valor);
        } else if (letra.equalsIgnoreCase("R")) {
            valor = 18;
            System.out.print(valor);
        } else if (letra.equalsIgnoreCase("S")) {
            valor = 19;
            System.out.print(valor);
        } else if (letra.equalsIgnoreCase("T")) {
            valor = 20;
            System.out.print(valor);
        } else if (letra.equalsIgnoreCase("U")) {
            valor = 21;
            System.out.print(valor);
        } else if (letra.equalsIgnoreCase("V")) {
            valor = 22;
            System.out.print(valor);
        } else if (letra.equalsIgnoreCase("W")) {
            valor = 23;
            System.out.print(valor);
        } else if (letra.equalsIgnoreCase("X")) {
            valor = 24;
            System.out.print(valor);
        } else if (letra.equalsIgnoreCase("Y")) {
            valor = 25;
            System.out.print(valor);
        } else if (letra.equalsIgnoreCase("Z")) {
            valor = 26;
            System.out.print(valor);
        }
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


