package superMarket;

public class Produto {
    private int codigo;
    private String nome;
    private double preco;
    private int estoque;

    public Produto() {

    }

    public Produto(int codigo, String nome, double preco, int estoque) {
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getEstoque() {
        return estoque;
    }

    public void setEstoque(int estoque) {
        this.estoque = estoque;
    }

    public boolean temEstoque(int quantidade) {
        return quantidade <= estoque;
    }

    public void baixarEstoque(int quantidade) {
        estoque = estoque - quantidade;
    }

    public void adicionarEstoque(int quantidade) {
        estoque = estoque + quantidade;
    }

    public static void imprimeCabecalho() {
        System.out.printf("%-6s %-25s %10s %8s%n", "COD", "NOME", "PREÇO", "ESTOQUE");
        System.out.println("-------------------------------------------------------");
    }

    public void imprime() {
        System.out.printf("%-6d %-25s %10s %8d%n", codigo, nome, String.format("R$ %.2f", preco), estoque);
    }

    public void imprimeDetalhes() {
        System.out.println("Código : " + codigo);
        System.out.println("Nome   : " + nome);
        System.out.printf("Preço  : R$ %.2f%n", preco);
        System.out.println("Estoque: " + estoque);
    }
}
