package FichasPraticas.Po04;

public class Circulo {
    private String cor;
    private double raio;

    public Circulo(String cor, double raio) {
        this.cor = cor;
        this.raio = raio;
    }

    public double calcularPerimetroCirculo() {
        return 3.14 * (this.raio * 2);
    }
    public double calcularAreaCirculo() {
        return 3.14 * (this.raio * this.raio);
    }

}
