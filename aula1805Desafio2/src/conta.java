//classes e funçoes

public class conta {
    String titular;
    double saldo;

    public void depositar(double valor) {
        this.saldo = this.saldo + valor;

    }

    public void Sacar(double valor) {
        if (this.saldo >= valor) {
            this.saldo = this.saldo - valor;

        } else {
            System.out.println("saldo insuficiente");
        }
    }

}
