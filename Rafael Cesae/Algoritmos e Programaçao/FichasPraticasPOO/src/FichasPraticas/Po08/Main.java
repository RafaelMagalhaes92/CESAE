package FichasPraticas.Po08;

public class Main {
    public static void main(String[] args) {
        Produto p1 = new Produto("Garrafa de Vinho Tinto", 43);
        Produto p2 = new Produto("Queijo da Serra", 17.90);
        Produto p3 = new Produto("Cheesecake Tiramissu", 27.50);

        p1.adquirirStock(9);
        p2.adquirirStock(20);
        p3.adquirirStock(5);

        p1.venderProduto(8);
        p3.venderProduto(10);
        p2.setPreco(15.99);
        p2.venderProduto(10);

        System.out.println("Produto 1: " + p1.getQuantidadeStock() + " unidades.");
        System.out.println("Produto 2: " + p2.getQuantidadeStock() + " unidades.");
        System.out.println("Produto 3: " + p3.getQuantidadeStock() + " unidades.");

    }
}
