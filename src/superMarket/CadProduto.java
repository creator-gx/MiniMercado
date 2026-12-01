package superMarket;

public class CadProduto {
    private final ListaProdutos listaProd;

    public CadProduto(ListaProdutos listaProd) {
        this.listaProd = listaProd;
    }

    public void menu() {
        int op;
        do {
            Screen.clear();
            Screen.titulo("PRODUTOS");
            System.out.println("1. Cadastrar Produto");
            System.out.println("2. Listar Produtos");
            System.out.println("3. Buscar Produto");
            System.out.println("4. Alterar Produto");
            System.out.println("5. Remover Produto");
            System.out.println("0. Voltar");
            System.out.println();
            op = Entrada.lerInt("Escolha uma opção: ");

            switch (op) {
                case 1:
                    cadastrar();
                    break;
                case 2:
                    listar();
                    break;
                case 3:
                    buscar();
                    break;
                case 4:
                    alterar();
                    break;
                case 5:
                    remover();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida!");
                    Screen.pressEnterToContinue();
            }
        } while (op != 0);
    }

    public void cadastrar() {
        Screen.clear();
        Screen.titulo("CADASTRAR PRODUTO");

        if (listaProd.estaCheia()) {
            System.out.println("Erro: limite de " + ListaProdutos.CAPACIDADE + " produtos atingido.");
            Screen.pressEnterToContinue();
            return;
        }

        int codigo = listaProd.proximoCodigo();
        System.out.println("Código do produto: " + codigo);

        String nome = Entrada.lerTexto("Digite o Nome: ");
        if (listaProd.nomeExiste(nome, -1)) {
            System.out.println();
            System.out.println("Erro: já existe um produto com esse nome.");
            Screen.pressEnterToContinue();
            return;
        }
        double preco = Entrada.lerPreco("Digite o Preço: ");
        int estoque = Entrada.lerInt("Digite a Quantidade em Estoque: ", 0);

        listaProd.adiciona(new Produto(codigo, nome, preco, estoque));
        listaProd.salvar();

        System.out.println();
        System.out.println("Produto cadastrado com sucesso!");
        Screen.pressEnterToContinue();
    }

    public void listar() {
        Screen.clear();
        Screen.titulo("LISTA DE PRODUTOS");
        listaProd.imprime();
        System.out.println();
        System.out.println("Total de produtos: " + listaProd.getQtde());
        Screen.pressEnterToContinue();
    }

    public void buscar() {
        Screen.clear();
        Screen.titulo("BUSCAR PRODUTO");
        System.out.println("1. Buscar por código");
        System.out.println("2. Buscar por nome");
        int tipo = Entrada.lerInt("Escolha: ");
        System.out.println();

        if (tipo == 1) {
            int codigo = Entrada.lerInt("Digite o Código: ");
            Produto p = listaProd.buscarPorCodigo(codigo);
            System.out.println();
            if (p == null) {
                System.out.println("Produto não encontrado.");
            } else {
                p.imprimeDetalhes();
            }
        } else if (tipo == 2) {
            String nome = Entrada.lerTexto("Digite o Nome (ou parte dele): ");
            System.out.println();
            if (listaProd.imprimePorNome(nome) == 0) {
                System.out.println("Nenhum produto encontrado.");
            }
        } else {
            System.out.println("Opção inválida!");
        }
        Screen.pressEnterToContinue();
    }

    public void alterar() {
        Screen.clear();
        Screen.titulo("ALTERAR PRODUTO");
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

        System.out.println();
        System.out.println("Pressione ENTER para manter o valor atual.");
        String nome = Entrada.lerTextoOpcional("Nome", p.getNome());
        if (listaProd.nomeExiste(nome, p.getCodigo())) {
            System.out.println("Erro: já existe outro produto com esse nome. Nome mantido.");
            nome = p.getNome();
        }
        double preco = Entrada.lerPrecoOpcional("Preço", p.getPreco());
        int estoque = Entrada.lerIntOpcional("Estoque", p.getEstoque(), 0);

        p.setNome(nome);
        p.setPreco(preco);
        p.setEstoque(estoque);
        listaProd.salvar();

        System.out.println();
        System.out.println("Produto alterado com sucesso!");
        Screen.pressEnterToContinue();
    }

    public void remover() {
        Screen.clear();
        Screen.titulo("REMOVER PRODUTO");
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

        System.out.println();
        p.imprimeDetalhes();
        System.out.println();
        if (Entrada.lerSimNao("Confirma a remoção?")) {
            listaProd.remover(codigo);
            listaProd.salvar();
            System.out.println("Produto removido com sucesso!");
        } else {
            System.out.println("Remoção cancelada.");
        }
        Screen.pressEnterToContinue();
    }
}