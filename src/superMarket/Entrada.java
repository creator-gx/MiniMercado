package superMarket;

import java.util.Scanner;

public class Entrada {

    private static final Scanner sc = new Scanner(System.in);

    public static String lerLinha() {
        if (!sc.hasNextLine()) {
            System.out.println();
            System.out.println("Entrada encerrada. Saindo do sistema.");
            System.exit(0);
        }
        return sc.nextLine().trim();
    }
    public static String lerTexto(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = lerLinha();
            if (texto.isEmpty()) {
                System.out.println("Erro: este campo é obrigatório.");
            } else if (texto.contains(";")) {
                System.out.println("Erro: o caractere ';' não é permitido.");
            } else {
                return texto;
            }
        }
    }
    public static String lerTextoOpcional(String mensagem, String valorAtual) {
        while (true) {
            System.out.print(mensagem + " [" + valorAtual + "]: ");
            String texto = lerLinha();
            if (texto.isEmpty()) {
                return valorAtual;
            }
            if (texto.contains(";")) {
                System.out.println("Erro: o caractere ';' não é permitido.");
            } else {
                return texto;
            }
        }
    }
    public static int lerInt(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = lerLinha();
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                System.out.println("Erro: digite um número inteiro válido.");
            }
        }
    }
    public static int lerInt(String mensagem, int minimo) {
        while (true) {
            int valor = lerInt(mensagem);
            if (valor >= minimo) {
                return valor;
            }
            System.out.println("Erro: o valor deve ser maior ou igual a " + minimo + ".");
        }
    }
    public static int lerIntOpcional(String mensagem, int valorAtual, int minimo) {
        while (true) {
            System.out.print(mensagem + " [" + valorAtual + "]: ");
            String texto = lerLinha();
            if (texto.isEmpty()) {
                return valorAtual;
            }
            try {
                int valor = Integer.parseInt(texto);
                if (valor >= minimo) {
                    return valor;
                }
                System.out.println("Erro: o valor deve ser maior ou igual a " + minimo + ".");
            } catch (NumberFormatException e) {
                System.out.println("Erro: digite um número inteiro válido.");
            }
        }
    }
    private static double converterDouble(String texto) {
        try {
            return Double.parseDouble(texto.replace(",", "."));
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    public static double lerPreco(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            double valor = converterDouble(lerLinha());
            if (valor > 0) {
                return valor;
            }
            System.out.println("Erro: digite um valor maior que zero (ex.: 5.50).");
        }
    }
    public static double lerPrecoOpcional(String mensagem, double valorAtual) {
        while (true) {
            System.out.printf("%s [%.2f]: ", mensagem, valorAtual);
            String texto = lerLinha();
            if (texto.isEmpty()) {
                return valorAtual;
            }
            double valor = converterDouble(texto);
            if (valor > 0) {
                return valor;
            }
            System.out.println("Erro: digite um valor maior que zero (ex.: 5.50).");
        }
    }
    public static boolean lerSimNao(String mensagem) {
        while (true) {
            System.out.print(mensagem + " (S/N): ");
            String texto = lerLinha().toUpperCase();
            if (texto.equals("S")) {
                return true;
            }
            if (texto.equals("N")) {
                return false;
            }
            System.out.println("Erro: responda apenas S ou N.");
        }
    }
}
