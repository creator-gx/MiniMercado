package superMarket;

public class ListaProdutos {
    public static final String ARQUIVO = "produtos.csv";
    public static final int CAPACIDADE = 100;

    private Produto lista[];
    private int qtde;

    public ListaProdutos() {
        lista = new Produto[CAPACIDADE];
        qtde = 0;
    }

    public int getQtde() {
        return qtde;
    }

    public Produto get(int indice) {
        return lista[indice];
    }

    public boolean estaCheia() {
        return qtde >= CAPACIDADE;
    }

    public boolean estaVazia() {
        return qtde == 0;
    }

    public int proximoCodigo() {
        int maior = 0;
        for (int i = 0; i < qtde; i++) {
            if (lista[i].getCodigo() > maior) {
                maior = lista[i].getCodigo();
            }
        }
        return maior + 1;
    }

    public boolean adiciona(Produto p) {
        if (estaCheia()) {
            return false;
        }
        lista[qtde] = p;
        qtde++;
        return true;
    }

    public int buscarIndice(int codigo) {
        for (int i = 0; i < qtde; i++) {
            if (lista[i].getCodigo() == codigo) {
                return i;
            }
        }
        return -1;
    }

    public Produto buscarPorCodigo(int codigo) {
        int i = buscarIndice(codigo);
        if (i == -1) {
            return null;
        }
        return lista[i];
    }

    public boolean nomeExiste(String nome, int codigoIgnorado) {
        for (int i = 0; i < qtde; i++) {
            if (lista[i].getCodigo() != codigoIgnorado && lista[i].getNome().equalsIgnoreCase(nome)) {
                return true;
            }
        }
        return false;
    }

    public int imprimePorNome(String trecho) {
        int encontrados = 0;
        for (int i = 0; i < qtde; i++) {
            if (lista[i].getNome().toLowerCase().contains(trecho.toLowerCase())) {
                if (encontrados == 0) {
                    Produto.imprimeCabecalho();
                }
                lista[i].imprime();
                encontrados++;
            }
        }
        return encontrados;
    }

    public boolean remover(int codigo) {
        int indice = buscarIndice(codigo);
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
            System.out.println("Nenhum produto cadastrado.");
            return;
        }
        Produto.imprimeCabecalho();
        for (int i = 0; i < qtde; i++) {
            lista[i].imprime();
        }
    }

    public int imprimeEstoqueBaixo(int limite) {
        int encontrados = 0;
        for (int i = 0; i < qtde; i++) {
            if (lista[i].getEstoque() <= limite) {
                if (encontrados == 0) {
                    Produto.imprimeCabecalho();
                }
                lista[i].imprime();
                encontrados++;
            }
        }
        return encontrados;
    }

    public void salvar() {
        Produto prods[] = new Produto[qtde];
        for (int i = 0; i < qtde; i++) {
            prods[i] = lista[i];
        }
        CsvUtil.salvar(prods, ARQUIVO, Produto.class);
    }

    public void carregarDados() {
        Produto[] prods = CsvUtil.ler(ARQUIVO, Produto.class);
        qtde = 0;
        for (int i = 0; i < prods.length && i < CAPACIDADE; i++) {
            if (prods[i].getCodigo() > 0 && buscarIndice(prods[i].getCodigo()) == -1) {
                adiciona(prods[i]);
            }
        }
    }
}
