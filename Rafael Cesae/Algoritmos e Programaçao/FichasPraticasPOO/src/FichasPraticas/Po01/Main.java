package FichasPraticas.Po01;

public class Main {
    public static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa("Rafael", 34, 1.70);
        Pessoa pessoa2 = new Pessoa("Egwaldino", 24, 1.76);

        System.out.println(pessoa1.getNome());
        System.out.println(pessoa1.getIdade());
        System.out.println(pessoa1.getAltura());

        System.out.println(pessoa2.getNome());
        System.out.println(pessoa2.getIdade());
        System.out.println(pessoa2.getAltura());
    }
}
