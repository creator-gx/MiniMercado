package superMarket;

public class Cliente {
    private String cpf;
    private String nome;
    private String telefone;
    private String email;
    public Cliente() {
    }
    public Cliente(String cpf, String nome, String telefone, String email) {
        this.cpf = cpf;
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }
    public String getCpf() {
        return cpf;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getTelefone() {
        return telefone;
    }
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public static String limparCpf(String cpf) {
        return cpf.replaceAll("[^0-9]", "");
    }
    public static boolean cpfValido(String cpf) {
        return limparCpf(cpf).length() == 11;
    }
    public static boolean emailValido(String email) {
        int arroba = email.indexOf('@');
        return arroba > 0 && email.indexOf('.', arroba) > arroba + 1 && !email.endsWith(".");
    }
    public static void imprimeCabecalho() {
        System.out.printf("%-12s %-22s %-16s %-25s%n", "CPF", "NOME", "TELEFONE", "EMAIL");
        System.out.println("------------------------------------------------------------------------------");
    }
    public void imprime() {
        System.out.printf("%-12s %-22s %-16s %-25s%n", cpf, nome, telefone, email);
    }
    public void imprimeDetalhes() {
        System.out.println("CPF     : " + cpf);
        System.out.println("Nome    : " + nome);
        System.out.println("Telefone: " + telefone);
        System.out.println("Email   : " + email);
    }
}
