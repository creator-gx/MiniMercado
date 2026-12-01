package superMarket;

public class MenuPrincipal {
    private ListaProdutos listaProdutos;
    private ListaClientes listaClientes;

    public MenuPrincipal() {
        listaProdutos = new ListaProdutos();
        listaProdutos.carregarDados();
        listaClientes = new ListaClientes();
        listaClientes.carregarDados();
    }

    public void mostrar() {
        int op;
        do {
            Screen.clear();
            System.out.println("----------------");
            System.out.println("* SUPER MARKET *");
            System.out.println("----------------");
            System.out.println();
            System.out.println("1. Produtos");
            System.out.println("2. Clientes");
            System.out.println("3. Realizar Compra");
            System.out.println("4. Controle de Estoque");
            System.out.println("0. Sair");
            System.out.println();
            op = Entrada.lerInt("Escolha uma opção: ");

            switch (op) {
                case 1:
                    new CadProduto(listaProdutos).menu();
                    break;
                case 2:
                    new CadCliente(listaClientes).menu();
                    break;
                case 3:
                    new RealizarCompra(listaProdutos, listaClientes).iniciar();
                    break;
                case 4:
                    new ControleEstoque(listaProdutos).menu();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida!");
                    Screen.pressEnterToContinue();
            }
        } while (op != 0);
    }
}