//aqui dentro eu chamo as funcçoes para instaciar ou atribuir o que criei no metodo CONTA.

public class App {
    public static void main(String[] args) throws Exception {

        conta conta1 = new conta();

        conta1.titular = "Bruno";
        conta1.saldo = 20.0;

        conta1.depositar(100.0);
        conta1.Sacar(150);
        conta1.Sacar(50);

        System.out.println("saldo atual: " + conta1.saldo);

    }
}
