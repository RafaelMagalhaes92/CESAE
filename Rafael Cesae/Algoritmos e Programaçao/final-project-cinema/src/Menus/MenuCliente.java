package Menus;

import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;

import static BiblitecaFuncoes.FuncoesGerais.esperarEnter;
import static BiblitecaFuncoes.FuncoesGerais.limparConsole;
import static FuncionalidadesCliente.ConsultarCartazCine.consultarCartaz;
import static FuncionalidadesCliente.NovoRegisto.novoRegisto;
import static FuncionalidadesCliente.PesquisarFilmes.pesquisarFilme;
import static FuncionalidadesCliente.ReservarBilhetes.salaParaReservarBilhete;
import static FuncionalidadesCliente.VizualizarMapaSala.escolherSala;

public class MenuCliente {
    /**
     * Função para visualizar o menu de cliente
     * @throws FileNotFoundException Caso o ficheiro não exista
     */
    public static void menuCliente() throws FileNotFoundException {
        Scanner input = new Scanner(System.in);
        int opcao;

        do {

            System.out.println("=========== CLIENTE =========== \n");

            System.out.println("1 - Novo registo");
            System.out.println("2 - Consultar cartaz cinematográfico");
            System.out.println("3 - Pesquisar filmes");
            System.out.println("4 - Visualizar mapa de uma sala");
            System.out.println("5 - Reservar bilhetes");
            System.out.println("6 - Recomendar filmes");
            System.out.println("7 - Quiz cinematográfico");
            System.out.println("0 - VOLTAR\n");

            System.out.println("================================== ");


            try {
                System.out.println("=== Escolha a opção pretendida ===");
                opcao = input.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("=== Valor inválido. Introduza um número para selecionar a sua opção ===\n");
                opcao = -1;
                input.nextLine(); //Limpar o buffer
            }


            switch (opcao) {
                case 1:
                    limparConsole();
                    novoRegisto();
                    break;
                case 2:
                    limparConsole();
                    consultarCartaz();
                    break;
                case 3:
                    limparConsole();
                    pesquisarFilme();
                    break;
                case 4:
                    limparConsole();
                    escolherSala();
                    break;
                case 5:
                    limparConsole();
                    salaParaReservarBilhete();
                    break;
                case 6:
                    //Recomendar filmes
                    break;
                case 7:
                    //Quiz cinematográfico
                    break;
                case 0:
                    System.out.println("Aguarde um momento ...\n");
                    limparConsole();
                    break;
                case -1:
                    break;
                default:
                    System.out.println("=== Opção Inválida ===\n");
            }
        } while (opcao != 0);
    }
}
