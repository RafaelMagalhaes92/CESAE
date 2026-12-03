package FichasPraticas.Po08;

public class Produto {
    private String nome;
    private double preco;
    private int quantidadeStock = 0;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidadeStock() {
        return quantidadeStock;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void adquirirStock (int stock){
        this.quantidadeStock += stock;
        System.out.println("Stock Adquirido!");
    }

    public void venderProduto (int quantidadeVenda) {
        if(this.quantidadeStock >= quantidadeVenda) {
            this.quantidadeStock -= quantidadeVenda;
            System.out.println("Sucesso! Total da compra: " + (this.preco * quantidadeVenda) + "€");
        } else {
            System.out.println("Quantidade em stock indisponivel");
        }
    }
}
