package FichasPraticas.Po09;

public class Main {
    public static void main(String[] args) {
        Funcionario func1 = new Funcionario("Rafael", "qualqueremail@arroba.com", "Engenharia Espacial", 1000000);

        System.out.println("Nome: " + func1.getNome());
        System.out.println("Email: " + func1.getEmail());
        System.out.println("Departamento: " + func1.getDepartamento());
        System.out.println("Salário: " + func1.getSalario() + "€");
        System.out.println("--------------------------");

        func1.aumentarSalario(5);

        System.out.println("--------------------------");
        System.out.println("Nome: " + func1.getNome());
        System.out.println("Email: " + func1.getEmail());
        System.out.println("Departamento: " + func1.getDepartamento());
        System.out.println("Salário: " + func1.getSalario() + "€");


    }
}
