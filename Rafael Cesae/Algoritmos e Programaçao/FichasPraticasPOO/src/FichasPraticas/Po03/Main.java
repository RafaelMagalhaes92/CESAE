package FichasPraticas.Po03;

public class Main {
    public static void main(String[] args) {
        Retangulo retangulo = new Retangulo("Verde", 5.2, 7.8);
        System.out.println("Area do retangulo é: " + retangulo.areaRectangulo());
        System.out.println("Perimetro do retagulo é: " + retangulo.perimetroRectangulo());
    }
}
