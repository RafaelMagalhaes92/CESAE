package FichasPraticas.Po02;

public class Main {
    public static void main(String[] args) {
        Edificio penafiel = new Edificio("Plaza","Rua dos Tremoços", "Penafiel", "Amarelo", 6, true);

        System.out.println(penafiel.getCidade());
        System.out.println(penafiel.getCorFachada());
        System.out.println(penafiel.getNome());
        System.out.println(penafiel.getRua());
        System.out.println(penafiel.getNumeroAndar());
        System.out.println(penafiel.isTemGaragem());

        penafiel.setCorFachada("Vermelho");

        System.out.println(penafiel.getCidade());
        System.out.println(penafiel.getCorFachada());
        System.out.println(penafiel.getNome());
        System.out.println(penafiel.getRua());
        System.out.println(penafiel.getNumeroAndar());
        System.out.println(penafiel.isTemGaragem());

        //não podemos alterar os dados dos outros atributos do edificio
        //porque foi criado um setter apenas para a cor
    }
}
