package FuncionalidadesAdmin;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import static BiblitecaFuncoes.FuncoesGerais.esperarEnter;
import static BiblitecaFuncoes.FuncoesGerais.limparConsole;

public class ReceitaPorSala {
    /**
     * Função que mostra a receita de bilhetes e receita total das salas de cinema
     * @throws FileNotFoundException Caso o ficheiro não exista
     */
    public static void receitaSala() throws FileNotFoundException {
        int bilhetesMar=0, bilhetesTerra=0, bilhetesSol=0;
        double totalVendasMar= 0,totalVendasTerra= 0, totalVendasSol= 0;

        File ficheiro = new File("GrandeEcraFicheiros/GrandeEcra_Bilhetes.csv");
        Scanner sc = new Scanner(ficheiro);

        sc.nextLine(); //Avançar cabeçalho

        while(sc.hasNextLine()){
            String linhaAtual = sc.nextLine();
            String[] elementosLinha = linhaAtual.split(";");

            if (elementosLinha[6].equals("Mar")){
                totalVendasMar +=Double.parseDouble(elementosLinha[10]);
                bilhetesMar++;
            }
            if (elementosLinha[6].equals("Terra")){
                totalVendasTerra +=Double.parseDouble(elementosLinha[10]);
                bilhetesTerra++;
            }
            if (elementosLinha[6].equals("Sol")){
                totalVendasSol +=Double.parseDouble(elementosLinha[10]);
                bilhetesSol++;
            }


        }
        System.out.println("Sala         Bilhetes         Receita (EUR)");
        System.out.println("------------------------------------------------------------------------");
        System.out.println("Sala Mar        " + bilhetesMar + "          " + totalVendasMar);
        System.out.println("Sala Mar        " + bilhetesTerra + "          " + totalVendasTerra);
        System.out.println("Sala Mar        " + bilhetesSol + "          " + totalVendasSol);
        System.out.println("------------------------------------------------------------------------");

        esperarEnter();
        limparConsole();

    }
}
