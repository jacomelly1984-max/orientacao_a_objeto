public class Produto {
    String nome;
    double preco;
    int qtdEstoque;

    public void adicionarEstoque(int quantidade) {
        this.qtdEstoque = this.qtdEstoque + quantidade;

        System.out.println("Estoque atualizado!");
    }

}
