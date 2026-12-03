package FichasPraticas.Po06;

public class Main {
    public static void main(String[] args) {
        Livro l1 = new Livro("Lusiadas", "Alberto Torrão", "Guerra", 670,"2566987446");
        Livro l2 = new Livro("Bota de Ouro","Cristano Ronaldo", "Ficçao cientifica", 5, "1234567890");

        l1.exibirDetalhes();
        l2.exibirDetalhes();
    }
}
