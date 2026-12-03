package FichasPraticas.Po04;

public class Main {
    public static void main(String[] args) {
        Circulo c1 = new Circulo("Roxo", 4);
        Circulo c2 = new Circulo("Azul", 7.8);


        System.out.println("Area = " + (c1.calcularAreaCirculo()));
        System.out.println("Perimetro = " + (c1.calcularPerimetroCirculo()));
        System.out.println("==========================");

        System.out.println("Area = " + (c2.calcularAreaCirculo()));
        System.out.println("Perimetro = " + (c2.calcularPerimetroCirculo()));

        if(c1.calcularAreaCirculo() < c2.calcularAreaCirculo()) {
            System.out.println("Area do maior = " + (c2.calcularAreaCirculo()));
        } else {
            System.out.println("Area do maior = " + (c1.calcularAreaCirculo()));
        }
    }
}
