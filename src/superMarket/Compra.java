package superMarket;

public class Compra {
    public static final int MAX_ITENS = 100;

    private final Cliente cliente;
    private final ItemCompra[] itens;
    private int qtdeItens;

    public Compra(Cliente cliente) {
        this.cliente = cliente;
        this.itens = new ItemCompra[MAX_ITENS];
        this.qtdeItens = 0;
    }
    public Cliente getCliente() {
        return cliente;
    }
    public int getQtdeItens() {
        return qtdeItens;
    }
    public boolean estaVazia() {
        return qtdeItens == 0;
    }
    public int quantidadeNaCompra(Produto p) {
        for (int i = 0; i < qtdeItens; i++) {
            if (itens[i].getProduto().getCodigo() == p.getCodigo()) {
                return itens[i].getQuantidade();
            }
        }
        return 0;
    }
    public int disponivel(Produto p) {
        return p.getEstoque() - quantidadeNaCompra(p);
    }
    public boolean adicionarItem(Produto p, int quantidade) {
        if (quantidade <= 0 || quantidade > disponivel(p)) {
            return false;
        }
        for (int i = 0; i < qtdeItens; i++) {
            if (itens[i].getProduto().getCodigo() == p.getCodigo()) {
                itens[i].somarQuantidade(quantidade);
                return true;
            }
        }
        if (qtdeItens >= MAX_ITENS) {
            return false;
        }
        itens[qtdeItens] = new ItemCompra(p, quantidade);
        qtdeItens++;
        return true;
    }
    public double getTotal() {
        double total = 0;
        for (int i = 0; i < qtdeItens; i++) {
            total = total + itens[i].getSubtotal();
        }
        return total;
    }
    public void imprimeItens() {
        System.out.printf("%-25s %5s %12s %12s%n", "PRODUTO", "QTD", "VL. UNIT.", "SUBTOTAL");
        System.out.println("-----------------------------------------------------------");
        for (int i = 0; i < qtdeItens; i++) {
            itens[i].imprime();
        }
        System.out.println("-----------------------------------------------------------");
        System.out.printf("%-44s %14s%n", "VALOR TOTAL DA COMPRA:", String.format("R$ %.2f", getTotal()));
    }
    public boolean finalizar() {
        for (int i = 0; i < qtdeItens; i++) {
            Produto p = itens[i].getProduto();
            if (!p.temEstoque(itens[i].getQuantidade())) {
                System.out.println("Erro: estoque insuficiente para " + p.getNome() + ".");
                return false;
            }
        }
        System.out.println("ATUALIZAÇÃO DO ESTOQUE");
        System.out.println("-----------------------------------------------------------");
        for (int i = 0; i < qtdeItens; i++) {
            Produto p = itens[i].getProduto();
            int estoqueAtual = p.getEstoque();
            p.baixarEstoque(itens[i].getQuantidade());
            System.out.println("Produto: " + p.getNome());
            System.out.println("Estoque atual: " + estoqueAtual);
            System.out.println("Quantidade comprada: " + itens[i].getQuantidade());
            System.out.println("Novo estoque: " + p.getEstoque());
            System.out.println();
        }
        return true;
    }
}
