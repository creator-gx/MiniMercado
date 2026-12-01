package superMarket;

public class ControleEstoque {
    private ListaProdutos listaProd;

    public ControleEstoque(ListaProdutos listaProd) {
        this.listaProd = listaProd;
    }
    public void menu() {
        int op;
        do {
            Screen.clear();
            Screen.titulo("CONTROLE DE ESTOQUE");
            System.out.println("1. Consultar Estoque");
            System.out.println("2. Repor Estoque");
            System.out.println("3. Produtos com Estoque Baixo");
            System.out.println("0. Voltar");
            System.out.println();
            op = Entrada.lerInt("Escolha uma opção: ");

            switch (op) {
                case 1:
                    consultar();
                    break;
                case 2:
                    repor();
                    break;
                case 3:
                    estoqueBaixo();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida!");
                    Screen.pressEnterToContinue();
            }
        } while (op != 0);
    }
    public void consultar() {
        Screen.clear();
        Screen.titulo("CONSULTAR ESTOQUE");
        listaProd.imprime();

        int totalUnidades = 0;
        for (int i = 0; i < listaProd.getQtde(); i++) {
            totalUnidades = totalUnidades + listaProd.get(i).getEstoque();
        }
        System.out.println();
        System.out.println("Total de unidades em estoque: " + totalUnidades);
        Screen.pressEnterToContinue();
    }
    public void repor() {
        Screen.clear();
        Screen.titulo("REPOR ESTOQUE");
        if (listaProd.estaVazia()) {
            System.out.println("Nenhum produto cadastrado.");
            Screen.pressEnterToContinue();
            return;
        }
        listaProd.imprime();
        System.out.println();
        int codigo = Entrada.lerInt("Digite o Código do produto: ");
        Produto p = listaProd.buscarPorCodigo(codigo);
        if (p == null) {
            System.out.println("Produto não encontrado.");
            Screen.pressEnterToContinue();
            return;
        }
        int quantidade = Entrada.lerInt("Quantidade a adicionar: ", 1);
        int estoqueAtual = p.getEstoque();
        p.adicionarEstoque(quantidade);
        listaProd.salvar();

        System.out.println();
        System.out.println("Produto: " + p.getNome());
        System.out.println("Estoque atual: " + estoqueAtual);
        System.out.println("Quantidade adicionada: " + quantidade);
        System.out.println("Novo estoque: " + p.getEstoque());
        System.out.println();
        System.out.println("Estoque atualizado com sucesso!");
        Screen.pressEnterToContinue();
    }

    public void estoqueBaixo() {
        Screen.clear();
        Screen.titulo("ESTOQUE BAIXO");
        int limite = Entrada.lerIntOpcional("Mostrar produtos com estoque até", 5, 0);
        System.out.println();
        if (listaProd.imprimeEstoqueBaixo(limite) == 0) {
            System.out.println("Nenhum produto com estoque menor ou igual a " + limite + ".");
        }
        Screen.pressEnterToContinue();
    }
}
