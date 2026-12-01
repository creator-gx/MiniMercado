package superMarket;

public class ListaClientes {
    public static final String ARQUIVO = "clientes.csv";
    public static final int CAPACIDADE = 100;

    private final Cliente[] lista;
    private int qtde;

    public ListaClientes() {
        lista = new Cliente[CAPACIDADE];
        qtde = 0;
    }

    public int getQtde() {
        return qtde;
    }

    public boolean estaCheia() {
        return qtde >= CAPACIDADE;
    }

    public boolean estaVazia() {
        return qtde == 0;
    }

    public boolean adiciona(Cliente c) {
        if (estaCheia()) {
            return false;
        }
        lista[qtde] = c;
        qtde++;
        return true;
    }

    public int buscarIndice(String cpf) {
        String cpfLimpo = Cliente.limparCpf(cpf);
        for (int i = 0; i < qtde; i++) {
            if (lista[i].getCpf().equals(cpfLimpo)) {
                return i;
            }
        }
        return -1;
    }

    public Cliente buscarPorCpf(String cpf) {
        int i = buscarIndice(cpf);
        if (i == -1) {
            return null;
        }
        return lista[i];
    }

    public int imprimePorNome(String trecho) {
        int encontrados = 0;
        for (int i = 0; i < qtde; i++) {
            if (lista[i].getNome().toLowerCase().contains(trecho.toLowerCase())) {
                if (encontrados == 0) {
                    Cliente.imprimeCabecalho();
                }
                lista[i].imprime();
                encontrados++;
            }
        }
        return encontrados;
    }

    public boolean remover(String cpf) {
        int indice = buscarIndice(cpf);
        if (indice == -1) {
            return false;
        }
        for (int i = indice; i < qtde - 1; i++) {
            lista[i] = lista[i + 1];
        }
        lista[qtde - 1] = null;
        qtde--;
        return true;
    }

    public void imprime() {
        if (estaVazia()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }
        Cliente.imprimeCabecalho();
        for (int i = 0; i < qtde; i++) {
            lista[i].imprime();
        }
    }

    public void salvar() {
        Cliente clientes[] = new Cliente[qtde];
        for (int i = 0; i < qtde; i++) {
            clientes[i] = lista[i];
        }
        CsvUtil.salvar(clientes, ARQUIVO, Cliente.class);
    }

    public void carregarDados() {
        Cliente[] clientes = CsvUtil.ler(ARQUIVO, Cliente.class);
        qtde = 0;
        for (int i = 0; i < clientes.length && i < CAPACIDADE; i++) {
            if (clientes[i].getCpf() != null && !clientes[i].getCpf().isEmpty()
                    && buscarIndice(clientes[i].getCpf()) == -1) {
                adiciona(clientes[i]);
            }
        }
    }
}