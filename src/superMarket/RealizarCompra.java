package superMarket;

public class RealizarCompra {
    private ListaProdutos listaProd;
    private ListaClientes listaCli;

    public RealizarCompra(ListaProdutos listaProd, ListaClientes listaCli) {
        this.listaProd = listaProd;
        this.listaCli = listaCli;
    }

    public void iniciar() {
        Screen.clear();
        Screen.titulo("REALIZAR COMPRA");

        if (listaProd.estaVazia()) {
            System.out.println("Não há produtos cadastrados para venda.");
            Screen.pressEnterToContinue();
            return;
        }

        Cliente cliente = null;
        if (Entrada.lerSimNao("Sou cadastrado?")) {
            String cpf = Entrada.lerTexto("Digite o CPF: ");
            cliente = listaCli.buscarPorCpf(cpf);
            if (cliente == null) {
                System.out.println("Cliente não encontrado.");
                if (!Entrada.lerSimNao("Deseja continuar a compra sem cadastro?")) {
                    System.out.println("Compra cancelada.");
                    Screen.pressEnterToContinue();
                    return;
                }
            } else {
                System.out.println("Bem-vindo(a), " + cliente.getNome() + "!");
                Screen.pressEnterToContinue();
            }
        }

        Compra compra = new Compra(cliente);

        String mensagem = "";
        while (true) {
            Screen.clear();
            Screen.titulo("REALIZAR COMPRA");
            imprimeCliente(compra);
            System.out.println();
            System.out.println("PRODUTOS DISPONÍVEIS");
            listaProd.imprime();
            System.out.println();

            if (!compra.estaVazia()) {
                System.out.println("ITENS DA COMPRA");
                compra.imprimeItens();
                System.out.println();
            }
            if (!mensagem.isEmpty()) {
                System.out.println(">> " + mensagem);
                System.out.println();
            }

            int codigo = Entrada.lerInt("Digite o código do produto (0 para finalizar): ");
            if (codigo == 0) {
                break;
            }

            Produto p = listaProd.buscarPorCodigo(codigo);
            if (p == null) {
                mensagem = "Erro: produto de código " + codigo + " não existe.";
                continue;
            }
            if (compra.disponivel(p) <= 0) {
                mensagem = "Erro: " + p.getNome() + " está sem estoque disponível.";
                continue;
            }

            int quantidade = Entrada.lerInt("Digite a quantidade de " + p.getNome() + ": ");
            if (quantidade <= 0) {
                mensagem = "Erro: a quantidade deve ser maior que zero.";
            } else if (quantidade > compra.disponivel(p)) {
                mensagem = "Erro: estoque insuficiente para " + p.getNome()
                        + ". Disponível: " + compra.disponivel(p) + ". Item não adicionado.";
            } else if (compra.adicionarItem(p, quantidade)) {
                mensagem = String.format("Item adicionado: %d x %s = R$ %.2f",
                        quantidade, p.getNome(), quantidade * p.getPreco());
            } else {
                mensagem = "Erro: não foi possível adicionar o item.";
            }
        }

        Screen.clear();
        Screen.titulo("RESUMO DA COMPRA");
        if (compra.estaVazia()) {
            System.out.println("Nenhum item foi adicionado. Compra cancelada.");
            Screen.pressEnterToContinue();
            return;
        }

        imprimeCliente(compra);
        System.out.println();
        compra.imprimeItens();
        System.out.println();

        if (!Entrada.lerSimNao("Confirmar a compra?")) {
            System.out.println("Compra cancelada. O estoque não foi alterado.");
            Screen.pressEnterToContinue();
            return;
        }

        System.out.println();
        if (compra.finalizar()) {
            listaProd.salvar();
            System.out.printf("Compra realizada com sucesso! Total: R$ %.2f%n", compra.getTotal());
        } else {
            System.out.println("A compra não foi realizada.");
        }
        Screen.pressEnterToContinue();
    }

    private void imprimeCliente(Compra compra) {
        if (compra.getCliente() == null) {
            System.out.println("Cliente: não cadastrado");
        } else {
            System.out.println("Cliente: " + compra.getCliente().getNome()
                    + " (CPF " + compra.getCliente().getCpf() + ")");
        }
    }
}
