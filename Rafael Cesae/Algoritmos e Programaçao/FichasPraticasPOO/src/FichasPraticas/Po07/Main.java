package FichasPraticas.Po07;

public class Main {
    public static void main(String[] args) {
        Aluno a1 = new Aluno("Egwaldino", 24, "egwaldino.eng.dotor@enterprise.com", "Software Developer", 17.7);
        Aluno a2 = new Aluno("Robson", 27, "cajucomsuco@soali.com", "Atropelador de veia", 15.2);
        Aluno a3 = new Aluno("Ronaldo", 45, "mister7bolasdouro@semEFA.com", "Desporto", 6);

        if(a1.situacaoAprovacao()) {
            System.out.println(a1.getNome() +  " Aprovado");
        } else {
            System.out.println(a1.getNome() + " Reprovado");
        }

        if(a3.situacaoAprovacao()){
            System.out.println(a3.getNome() + " Aprovado");
        } else {
            System.out.println(a3.getNome() + " Reprovado");
        }
    }
}
