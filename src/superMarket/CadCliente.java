package superMarket;

public class CadCliente {
    private final ListaClientes lista;

    public CadCliente(ListaClientes lista) {
        this.lista = lista;
    }

    public void menu() {
        int op;
        do {
            Screen.clear();
            Screen.titulo("CLIENTES");
            System.out.println("1. Cadastrar Cliente");
            System.out.println("2. Listar Clientes");
            System.out.println("3. Buscar Cliente");
            System.out.println("4. Alterar Cliente");
            System.out.println("5. Remover Cliente");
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

    private String lerCpf() {
        while (true) {
            String cpf = Entrada.lerTexto("Digite o CPF: ");
            if (Cliente.cpfValido(cpf)) {
                return Cliente.limparCpf(cpf);
            }
            System.out.println("Erro: o CPF deve ter 11 dígitos.");
        }
    }

    private String lerEmail(String valorAtual) {
        while (true) {
            String email;
            if (valorAtual == null) {
                email = Entrada.lerTexto("Digite o Email: ");
            } else {
                email = Entrada.lerTextoOpcional("Email", valorAtual);
            }
            if (Cliente.emailValido(email)) {
                return email;
            }
            System.out.println("Erro: email inválido (ex.: johndoe@email.com).");
        }
    }
    public void cadastrar() {
        Screen.clear();
        Screen.titulo("CADASTRAR CLIENTE");

        if (lista.estaCheia()) {
            System.out.println("Erro: limite de " + ListaClientes.CAPACIDADE + " clientes atingido.");
            Screen.pressEnterToContinue();
            return;
        }

        String cpf = lerCpf();
        if (lista.buscarPorCpf(cpf) != null) {
            System.out.println();
            System.out.println("Erro: já existe um cliente cadastrado com esse CPF.");
            Screen.pressEnterToContinue();
            return;
        }
        String nome = Entrada.lerTexto("Digite o Nome: ");
        String telefone = Entrada.lerTexto("Digite o Telefone: ");
        String email = lerEmail(null);

        lista.adiciona(new Cliente(cpf, nome, telefone, email));
        lista.salvar();

        System.out.println();
        System.out.println("Cliente cadastrado com sucesso!");
        Screen.pressEnterToContinue();
    }

    public void listar() {
        Screen.clear();
        Screen.titulo("LISTA DE CLIENTES");
        lista.imprime();
        System.out.println();
        System.out.println("Total de clientes: " + lista.getQtde());
        Screen.pressEnterToContinue();
    }

    public void buscar() {
        Screen.clear();
        Screen.titulo("BUSCAR CLIENTE");
        System.out.println("1. Buscar por CPF");
        System.out.println("2. Buscar por nome");
        int tipo = Entrada.lerInt("Escolha: ");
        System.out.println();

        if (tipo == 1) {
            String cpf = Entrada.lerTexto("Digite o CPF: ");
            Cliente c = lista.buscarPorCpf(cpf);
            System.out.println();
            if (c == null) {
                System.out.println("Cliente não encontrado.");
            } else {
                c.imprimeDetalhes();
            }
        } else if (tipo == 2) {
            String nome = Entrada.lerTexto("Digite o Nome (ou parte dele): ");
            System.out.println();
            if (lista.imprimePorNome(nome) == 0) {
                System.out.println("Nenhum cliente encontrado.");
            }
        } else {
            System.out.println("Opção inválida!");
        }
        Screen.pressEnterToContinue();
    }

    public void alterar() {
        Screen.clear();
        Screen.titulo("ALTERAR CLIENTE");
        if (lista.estaVazia()) {
            System.out.println("Nenhum cliente cadastrado.");
            Screen.pressEnterToContinue();
            return;
        }
        lista.imprime();
        System.out.println();

        String cpf = Entrada.lerTexto("Digite o CPF do cliente: ");
        Cliente c = lista.buscarPorCpf(cpf);
        if (c == null) {
            System.out.println("Cliente não encontrado.");
            Screen.pressEnterToContinue();
            return;
        }

        System.out.println();
        System.out.println("Pressione ENTER para manter o valor atual. (O CPF não pode ser alterado.)");
        c.setNome(Entrada.lerTextoOpcional("Nome", c.getNome()));
        c.setTelefone(Entrada.lerTextoOpcional("Telefone", c.getTelefone()));
        c.setEmail(lerEmail(c.getEmail()));
        lista.salvar();

        System.out.println();
        System.out.println("Cliente alterado com sucesso!");
        Screen.pressEnterToContinue();
    }

    public void remover() {
        Screen.clear();
        Screen.titulo("REMOVER CLIENTE");
        if (lista.estaVazia()) {
            System.out.println("Nenhum cliente cadastrado.");
            Screen.pressEnterToContinue();
            return;
        }
        lista.imprime();
        System.out.println();

        String cpf = Entrada.lerTexto("Digite o CPF do cliente: ");
        Cliente c = lista.buscarPorCpf(cpf);
        if (c == null) {
            System.out.println("Cliente não encontrado.");
            Screen.pressEnterToContinue();
            return;
        }

        System.out.println();
        c.imprimeDetalhes();
        System.out.println();
        if (Entrada.lerSimNao("Confirma a remoção?")) {
            lista.remover(cpf);
            lista.salvar();
            System.out.println("Cliente removido com sucesso!");
        } else {
            System.out.println("Remoção cancelada.");
        }
        Screen.pressEnterToContinue();
    }
}
