package superMarket;

public class Screen {

    public static final String LINHA = "------------------------------------";

    public static void clear() {
        try {
            String os = System.getProperty("os.name").toLowerCase();
            if (os.contains("win")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            System.out.println("\n\n");
        }
    }

    public static void titulo(String texto) {
        int espacos = (LINHA.length() - texto.length()) / 2;
        if (espacos < 0) {
            espacos = 0;
        }
        System.out.println(LINHA);
        System.out.println(" ".repeat(espacos) + texto);
        System.out.println(LINHA);
        System.out.println();
    }

    public static void pressEnterToContinue() {
        System.out.println();
        System.out.print("Pressione ENTER para continuar...");
        Entrada.lerLinha();
    }
}
