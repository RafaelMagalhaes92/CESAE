package FichasPraticas.Po05;

public class Main {
    public static void main(String[] args) {
        Carro c1 = new Carro("Red Bull Racing", "RB22","azul", 2026);
        Carro c2 = new Carro("Toyota", "Supra", "roxo", 2015);

        c1.ligar();
        c2.ligar();
    }
}
