package FichasPraticas.Po03;

public class Retangulo {
    // Variaveis de instancia

    private String cor;
    private double largura;
    private double altura;


    // Construtor
    public Retangulo(String cor, double largura, double altura) {
        this.cor = cor;
        this.largura = largura;
        this.altura = altura;
    }

    // Metodos "normais"
    public double areaRectangulo (){
        return this.altura * this.largura;
    }

    public double perimetroRectangulo (){
        return (this.altura + this.largura) * 2;
    }

}
