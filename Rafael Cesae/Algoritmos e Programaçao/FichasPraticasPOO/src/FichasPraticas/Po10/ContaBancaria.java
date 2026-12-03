package FichasPraticas.Po10;

public class ContaBancaria {
    private String iban;
    private String titular;
    private double saldo = 0;

    public ContaBancaria(String iban, String titular) {
        this.iban = iban;
        this.titular = titular;
    }

    public void depositar(double dinheiros) {
        this.saldo += dinheiros;
        System.out.println(dinheiros + "€ depositados no sua conta " + this.iban);
    }

    public void levantar(double dinheiros) {
        if(dinheiros <= this.saldo){
            this.saldo -= dinheiros;
            System.out.println(dinheiros + "€ Levantados da sua conta " + this.iban);
        } else {
            System.out.println("Saldo insuficiente na conta " + this.iban);
            System.out.println("Levantamento de " + dinheiros + "€ foi recusado.");
        }
    }

    public void transferencia (String cDestino, double vTransferir) {

    }
}
