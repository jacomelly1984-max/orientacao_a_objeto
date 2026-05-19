public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Aqui é a main");

        Cliente cliente1 = new Cliente();

        cliente1.nome = "mauricio";
        cliente1.idade = 23;
        cliente1.cpf = "12345678910";
        cliente1.saldoEmLoja = 100.0;

        System.out.println(cliente1.nome);

        Cliente cliente2 = new Cliente();

        cliente2.nome = "alex";
        cliente2.idade = 20;
        cliente2.cpf = "12345678910";
        cliente2.saldoEmLoja = 200.0;

        System.out.println(cliente2.nome);

    }
}
