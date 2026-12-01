package superMarket;

public class ItemCompra {
    private Produto produto;
    private int quantidade;

    public ItemCompra(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public Produto getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void somarQuantidade(int quantidade) {
        this.quantidade = this.quantidade + quantidade;
    }

    public double getSubtotal() {
        return produto.getPreco() * quantidade;
    }

    public void imprime() {
        System.out.printf("%-25s %5d %12s %12s%n", produto.getNome(), quantidade,
                String.format("R$ %.2f", produto.getPreco()), String.format("R$ %.2f", getSubtotal()));
    }
}
